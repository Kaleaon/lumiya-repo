package com.lumiyaviewer.lumiya.voice;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.support.v4.content.ContextCompat;
import com.lumiyaviewer.lumiya.voice.common.VoicePluginMessageType;
import com.lumiyaviewer.lumiya.voice.common.VoicePluginMessenger;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceAcceptCall;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceAudioProperties;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceConnectChannel;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceEnableMic;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceInitialize;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceInitializeReply;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceLogin;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceRejectCall;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceSet3DPosition;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceSetAudioProperties;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceTerminateCall;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceBluetoothState;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VoiceService extends Service {
    public static final int MESSAGE_PERMISSION_RESULTS = 300;
    private static final int REQUIRED_APP_VERSION = 60;
    public static final int STREAM_TYPE_BLUETOOTH = 6;
    private static VoiceService serviceInstance = null;
    private final Handler mainThreadHandler = new Handler();
    private VivoxController vivoxController = null;
    private boolean isServiceBound = false;
    private Messenger toAppMessenger = null;
    private boolean bluetoothReceiverRegistered = false;
    private final AtomicInteger bluetoothScoState = new AtomicInteger(-1);
    private AudioManager audioManager = null;
    private AudioStreamVolumeObserver audioStreamVolumeObserver = null;
    private final Messenger mMessenger = new Messenger(new IncomingHandler());
    private final BroadcastReceiver bluetoothScoIntentReceiver = new BroadcastReceiver() { // from class: com.lumiyaviewer.lumiya.voice.VoiceService.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            VoiceService.this.handleBluetoothStateIntent(intent);
        }
    };
    private final AudioStreamVolumeObserver.OnAudioStreamVolumeChangedListener audioVolumeChangeListener = new AudioStreamVolumeObserver.OnAudioStreamVolumeChangedListener() { // from class: com.lumiyaviewer.lumiya.voice.VoiceService.2
        @Override // com.lumiyaviewer.lumiya.voice.AudioStreamVolumeObserver.OnAudioStreamVolumeChangedListener
        public void onAudioStreamVolumeChanged(int audioStreamType, int volume) {
            Debug.Printf("Voice: audio volume changed: %d", Integer.valueOf(volume));
            VoiceService.this.updateAudioProperties();
        }
    };

    @Nullable
    static VoiceService getServiceInstance() {
        return serviceInstance;
    }

    @SuppressLint({"HandlerLeak"})
    private class IncomingHandler extends Handler {
        private IncomingHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 200 && (msg.obj instanceof Bundle)) {
                Bundle bundle = (Bundle) msg.obj;
                if (bundle.containsKey("message") && bundle.containsKey("messageType")) {
                    try {
                        VoicePluginMessageType type = VoicePluginMessageType.valueOf(bundle.getString("messageType"));
                        Debug.Printf("Voice: service message: %s", type);
                        switch (type) {
                            case VoiceInitialize:
                                VoiceService.this.onVoiceInitialize(new VoiceInitialize(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceLogin:
                                VoiceService.this.onVoiceLogin(new VoiceLogin(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceConnectChannel:
                                VoiceService.this.onVoiceConnectChannel(new VoiceConnectChannel(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceSet3DPosition:
                                VoiceService.this.onVoiceSet3DPosition(new VoiceSet3DPosition(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceRejectCall:
                                VoiceService.this.onVoiceRejectCall(new VoiceRejectCall(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceAcceptCall:
                                VoiceService.this.onVoiceAcceptCall(new VoiceAcceptCall(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceTerminateCall:
                                VoiceService.this.onVoiceTerminateCall(new VoiceTerminateCall(bundle.getBundle("message")), msg.replyTo);
                                break;
                            case VoiceEnableMic:
                                VoiceService.this.onVoiceEnableMic(new VoiceEnableMic(bundle.getBundle("message")));
                                break;
                            case VoiceLogout:
                                VoiceService.this.onVoiceLogout(msg.replyTo);
                                break;
                            case VoiceSetAudioProperties:
                                VoiceService.this.onVoiceSetAudioProperties(new VoiceSetAudioProperties(bundle.getBundle("message")));
                                break;
                        }
                        return;
                    } catch (Exception e) {
                        Debug.Warning(e);
                        return;
                    }
                }
                return;
            }
            if (msg.what == 300 && (msg.obj instanceof Messenger)) {
                VoiceService.this.onVoicePermissionResults((Messenger) msg.obj, msg.arg1 != 0);
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        serviceInstance = this;
        this.audioManager = (AudioManager) getSystemService("audio");
        this.audioStreamVolumeObserver = new AudioStreamVolumeObserver(this);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.isServiceBound = true;
        return this.mMessenger.getBinder();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Debug.Printf("Voice: service is unbound", new Object[0]);
        this.isServiceBound = false;
        if (this.vivoxController != null) {
            this.vivoxController.Logout(null);
        }
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (this.vivoxController != null) {
            this.vivoxController.setIncomingMessenger(null);
        }
        if (this.bluetoothReceiverRegistered) {
            this.bluetoothReceiverRegistered = false;
            unregisterReceiver(this.bluetoothScoIntentReceiver);
        }
        if (this.audioStreamVolumeObserver != null) {
            this.audioStreamVolumeObserver.stop();
            this.audioStreamVolumeObserver = null;
        }
        this.toAppMessenger = null;
        this.audioManager = null;
        serviceInstance = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBluetoothStateIntent(Intent intent) {
        int state = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
        this.bluetoothScoState.set(state);
        if (this.vivoxController != null) {
            this.vivoxController.onBluetoothScoStateChanged(state);
        }
        updateAudioProperties();
    }

    void updateAudioProperties() {
        Messenger messenger;
        VoiceBluetoothState state;
        if (this.vivoxController != null && this.audioManager != null && (messenger = this.toAppMessenger) != null) {
            boolean bluetoothScoOn = this.audioManager.isBluetoothScoOn();
            int streamType = bluetoothScoOn ? 6 : 0;
            int streamVolume = this.audioManager.getStreamVolume(streamType);
            int streamMaxVolume = this.audioManager.getStreamMaxVolume(streamType);
            float speakerVolume = streamVolume / streamMaxVolume;
            boolean speakerphoneOn = this.audioManager.isSpeakerphoneOn();
            if (bluetoothScoOn) {
                state = VoiceBluetoothState.Active;
            } else {
                switch (this.bluetoothScoState.get()) {
                    case 0:
                        state = VoiceBluetoothState.Disconnected;
                        break;
                    case 1:
                        state = VoiceBluetoothState.Connected;
                        break;
                    case 2:
                        state = VoiceBluetoothState.Connecting;
                        break;
                    default:
                        state = VoiceBluetoothState.Error;
                        break;
                }
            }
            VoicePluginMessenger.sendMessage(messenger, VoicePluginMessageType.VoiceAudioProperties, new VoiceAudioProperties(speakerVolume, speakerphoneOn, state), null);
        }
    }

    private void registerForBluetoothScoIntentBroadcast() {
        if (Build.VERSION.SDK_INT >= 14 && !this.bluetoothReceiverRegistered) {
            try {
                this.bluetoothReceiverRegistered = true;
                IntentFilter filter = new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                Intent initialIntent = registerReceiver(this.bluetoothScoIntentReceiver, filter);
                if (initialIntent != null) {
                    handleBluetoothStateIntent(initialIntent);
                }
            } catch (Exception e) {
                Debug.Warning(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceInitialize(VoiceInitialize message, Messenger replyTo) {
        try {
            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            if (message.appVersionCode < 60) {
                VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceInitializeReply, new VoiceInitializeReply(pInfo.versionCode, getString(2131099681), false), null);
            } else {
                int permissionCheck = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO");
                if (permissionCheck != 0) {
                    Intent intent = new Intent(this, (Class<?>) VoicePermissionRequestActivity.class);
                    intent.addFlags(1342177280);
                    intent.putExtra("voiceInitMessage", message.toBundle());
                    intent.putExtra("voiceInitReplyTo", replyTo);
                    startActivity(intent);
                } else {
                    onVoicePermissionResults(replyTo, true);
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Debug.Warning(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoicePermissionResults(Messenger replyTo, boolean granted) {
        try {
            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            String errorMessage = null;
            if (granted) {
                if (this.vivoxController == null) {
                    Debug.Printf("Voice: Creating new Vivox controller", new Object[0]);
                    try {
                        this.vivoxController = VivoxController.getInstance(this, this.mainThreadHandler, this.mMessenger);
                    } catch (VivoxController.VivoxInitException e) {
                        Debug.Warning(e);
                        errorMessage = e.getMessage();
                    }
                }
            } else {
                errorMessage = getString(2131099683);
            }
            VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceInitializeReply, new VoiceInitializeReply(pInfo.versionCode, errorMessage, true), null);
            if (errorMessage == null) {
                this.toAppMessenger = replyTo;
                registerForBluetoothScoIntentBroadcast();
                updateAudioProperties();
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Debug.Warning(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceLogin(VoiceLogin message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.Login(message.voiceLoginInfo, replyTo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceConnectChannel(VoiceConnectChannel message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.ConnectChannel(message.voiceChannelInfo, message.channelCredentials, replyTo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceSet3DPosition(VoiceSet3DPosition message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.Set3DPosition(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceRejectCall(VoiceRejectCall message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.RejectCall(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceAcceptCall(VoiceAcceptCall message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.AcceptCall(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceTerminateCall(VoiceTerminateCall message, Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.TerminateCall(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceEnableMic(VoiceEnableMic message) {
        if (this.vivoxController != null) {
            this.vivoxController.EnableVoiceMic(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceLogout(Messenger replyTo) {
        if (this.vivoxController != null) {
            this.vivoxController.Logout(replyTo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVoiceSetAudioProperties(VoiceSetAudioProperties message) {
        if (this.vivoxController != null) {
            this.vivoxController.SetAudioProperties(message);
        }
    }

    void listenForVolumeChanges(boolean enable) {
        if (this.audioStreamVolumeObserver != null) {
            if (enable) {
                this.audioStreamVolumeObserver.start(new int[]{0, 6}, this.audioVolumeChangeListener);
                updateAudioProperties();
            } else {
                this.audioStreamVolumeObserver.stop();
            }
        }
    }

    public void setVolume(float speakerVolume) {
        if (this.audioManager != null) {
            boolean bluetoothScoOn = this.audioManager.isBluetoothScoOn();
            int streamType = bluetoothScoOn ? 6 : 0;
            int maxVolume = this.audioManager.getStreamMaxVolume(streamType);
            int targetVolume = Math.round(maxVolume * speakerVolume);
            this.audioManager.setStreamVolume(streamType, targetVolume, 0);
        }
    }
}
