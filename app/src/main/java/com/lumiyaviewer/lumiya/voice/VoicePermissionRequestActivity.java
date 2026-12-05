package com.lumiyaviewer.lumiya.voice;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.annotation.Nullable;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AppCompatActivity;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
public class VoicePermissionRequestActivity extends AppCompatActivity {
    private static final int PERMISSION_AUDIO_REQUEST_CODE = 100;
    static final String VOICE_INIT_MESSAGE = "voiceInitMessage";
    static final String VOICE_INIT_REPLY_TO = "voiceInitReplyTo";
    private boolean serviceBound = false;
    private Messenger serviceMessenger = null;
    private final ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.lumiyaviewer.lumiya.voice.VoicePermissionRequestActivity.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            VoicePermissionRequestActivity.this.serviceMessenger = new Messenger(iBinder);
            ActivityCompat.requestPermissions(VoicePermissionRequestActivity.this, new String[]{"android.permission.RECORD_AUDIO"}, 100);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            VoicePermissionRequestActivity.this.serviceMessenger = null;
        }
    };

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int permissionCheck = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO");
        if (permissionCheck != 0) {
            Intent intent = new Intent(this, (Class<?>) VoiceService.class);
            this.serviceBound = bindService(intent, this.serviceConnection, 1);
        } else {
            handlePermissionGranted(true);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, @Nonnull String[] permissions, @Nonnull int[] grantResults) {
        Debug.Printf("Cardboard: onRequestPermissionResult, code %d", Integer.valueOf(requestCode));
        if (requestCode == 100) {
            if (grantResults.length > 0 && grantResults[0] == 0) {
                handlePermissionGranted(true);
            } else {
                handlePermissionGranted(false);
            }
        }
    }

    private void handlePermissionGranted(boolean granted) {
        if (this.serviceMessenger != null) {
            Intent intent = getIntent();
            if (intent.hasExtra(VOICE_INIT_REPLY_TO)) {
                Message msg = Message.obtain();
                msg.what = VoiceService.MESSAGE_PERMISSION_RESULTS;
                msg.arg1 = granted ? 1 : 0;
                msg.obj = intent.getParcelableExtra(VOICE_INIT_REPLY_TO);
                try {
                    this.serviceMessenger.send(msg);
                } catch (RemoteException e) {
                    Debug.Warning(e);
                }
            }
        }
        finish();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.serviceBound) {
            this.serviceBound = false;
            unbindService(this.serviceConnection);
        }
        super.onDestroy();
    }
}
