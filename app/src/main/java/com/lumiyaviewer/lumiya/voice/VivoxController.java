package com.lumiyaviewer.lumiya.voice;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.lumiyaviewer.lumiya.voice.common.VoicePluginMessageType;
import com.lumiyaviewer.lumiya.voice.common.VoicePluginMessenger;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceAcceptCall;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceChannelClosed;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceChannelStatus;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceEnableMic;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceLoginStatus;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceRejectCall;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceRinging;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceSet3DPosition;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceSetAudioProperties;
import com.lumiyaviewer.lumiya.voice.common.messages.VoiceTerminateCall;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceAudioDevice;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceChannelInfo;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceChatInfo;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceLoginInfo;
import com.lumiyaviewer.lumiya.voice.voicecon.VoiceAccountConnection;
import com.lumiyaviewer.lumiya.voice.voicecon.VoiceConnector;
import com.lumiyaviewer.lumiya.voice.voicecon.VoiceException;
import com.lumiyaviewer.lumiya.voice.voicecon.VoiceSession;
import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_event_type;
import com.vivox.service.vx_evt_base_t;
import com.vivox.service.vx_evt_media_stream_updated_t;
import com.vivox.service.vx_evt_participant_updated_t;
import com.vivox.service.vx_evt_session_added_t;
import com.vivox.service.vx_evt_session_removed_t;
import com.vivox.service.vx_message_base_t;
import com.vivox.service.vx_session_media_state;
import com.vivox.service.vx_termination_status;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VivoxController implements VivoxMessageController.OnVivoxMessageListener {
    private final AudioManager audioManager;
    private final Handler controllerHandler;
    private final Thread controllerThread;
    private final Handler mainThreadHandler;
    private final VivoxMessageController messageController;
    private static final Object instanceLock = new Object();
    private static VivoxController instance = null;
    private final AtomicReference<Messenger> incomingMessengerRef = new AtomicReference<>(null);
    private final Map<String, VoiceSession> voiceSessions = Collections.synchronizedMap(new HashMap());
    private final Map<String, VoiceChannelInfo> outgoingRequests = Collections.synchronizedMap(new HashMap());
    private final Object controllerReadyLock = new Object();
    private int bluetoothScoState = -1;
    private boolean controllerReady = false;

    @Nullable
    private Messenger connectedMessenger = null;

    @Nullable
    private VoiceConnector voiceConnector = null;

    @Nullable
    private VoiceAccountConnection voiceAccountConnection = null;
    private boolean localMicEnabled = false;

    public static VivoxController getInstance(Context context, Handler handler, Messenger messenger) throws VivoxInitException {
        throw new VivoxInitException("Voice unavailable: Vivox native libraries were removed in the 64-bit build; the WebRTC voice client is not yet available");
    }

    public static class VivoxInitException extends Exception {
        public VivoxInitException(String message) {
            super(message);
        }

        public VivoxInitException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    private VivoxController(Context context, Handler mainThreadHandler) throws VivoxInitException {
        try {
            int rc = VxClientProxy.vx_initialize();
            if (rc != 0) {
                throw new VivoxInitException("Failed to initialize voice subsystem");
            }
            this.mainThreadHandler = mainThreadHandler;
            this.audioManager = (AudioManager) context.getSystemService("audio");
            ControllerThread cThread = new ControllerThread();
            this.controllerThread = new Thread(cThread, "VivoxController");
            this.controllerThread.start();
            try {
                synchronized (this.controllerReadyLock) {
                    while (!this.controllerReady) {
                        this.controllerReadyLock.wait();
                    }
                    this.controllerHandler = cThread.handler;
                    this.messageController = cThread.messageController;
                }
            } catch (InterruptedException e) {
                throw new VivoxInitException("Failed to initialize voice subsystem", e);
            }
        } catch (UnsatisfiedLinkError e2) {
            throw new VivoxInitException("Failed to initialize voice subsystem", e2);
        }
    }

    void setIncomingMessenger(Messenger incomingMessenger) {
        this.incomingMessengerRef.set(incomingMessenger);
    }

    Messenger getIncomingMessenger() {
        return this.incomingMessengerRef.get();
    }

    private class ControllerThread implements Runnable {
        private Handler handler;
        private VivoxMessageController messageController;

        private ControllerThread() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.handler = new Handler();
            this.messageController = new VivoxMessageController(VivoxController.this);
            synchronized (VivoxController.this.controllerReadyLock) {
                VivoxController.this.controllerReady = true;
                VivoxController.this.controllerReadyLock.notifyAll();
            }
            Looper.loop();
        }
    }

    @Override // com.lumiyaviewer.lumiya.voice.VivoxMessageController.OnVivoxMessageListener
    public void onVivoxMessage(vx_message_base_t vxMessage) {
        Debug.Printf("Voice: got vivox message: %s", vxMessage);
    }

    @Override // com.lumiyaviewer.lumiya.voice.VivoxMessageController.OnVivoxMessageListener
    public void onVivoxEvent(vx_evt_base_t vxEvent) {
        vx_evt_media_stream_updated_t mediaStreamUpdated;
        UUID agentUUID;
        VoiceSession session;
        Debug.Printf("Voice: got vivox event: %s", vxEvent);
        if (vxEvent != null) {
            vx_event_type type = vxEvent.getType();
            Debug.Printf("Voice: vx_event_type %s", type);
            if (type == vx_event_type.evt_session_added) {
                vx_evt_session_added_t sessionAdded = VxClientProxy.vx_message_base_t2vx_evt_session_added_t(vxEvent.getMessage());
                if (sessionAdded != null) {
                    VoiceChannelInfo outgoingRequest = this.outgoingRequests.remove(sessionAdded.getUri());
                    VoiceSession newSession = new VoiceSession(this.messageController, sessionAdded, outgoingRequest);
                    this.voiceSessions.put(newSession.getHandle(), newSession);
                    Debug.Printf("Voice: session added: %s (%s)", newSession.getHandle(), newSession.getVoiceChannelInfo().voiceChannelURI);
                    updateSessionState(newSession);
                    return;
                }
                return;
            }
            if (type == vx_event_type.evt_session_removed) {
                vx_evt_session_removed_t sessionRemoved = VxClientProxy.vx_message_base_t2vx_evt_session_removed_t(vxEvent.getMessage());
                if (sessionRemoved != null && (session = this.voiceSessions.remove(sessionRemoved.getSession_handle())) != null) {
                    Debug.Printf("Voice: session removed: %s", session.getVoiceChannelInfo().voiceChannelURI);
                    if (session.setState(VoiceChatInfo.VoiceChatState.None)) {
                        updateSessionState(session);
                    }
                    VoicePluginMessenger.sendMessage(this.connectedMessenger, VoicePluginMessageType.VoiceChannelClosed, new VoiceChannelClosed(session.getVoiceChannelInfo()), this.incomingMessengerRef.get());
                    return;
                }
                return;
            }
            if (type == vx_event_type.evt_participant_updated) {
                vx_evt_participant_updated_t participantUpdated = VxClientProxy.vx_message_base_t2vx_evt_participant_updated_t(vxEvent.getMessage());
                if (participantUpdated != null) {
                    VoiceAccountConnection voiceAccountConnection = this.voiceAccountConnection;
                    VoiceSession session2 = this.voiceSessions.get(participantUpdated.getSession_handle());
                    if (session2 != null && voiceAccountConnection != null) {
                        boolean isSpeaking = participantUpdated.getIs_speaking() != 0;
                        UUID speakerID = VoiceChannelInfo.agentUUIDFromURI(participantUpdated.getParticipant_uri());
                        boolean isMine = Objects.equal(speakerID, voiceAccountConnection.getVoiceLoginInfo().agentUUID);
                        Debug.Printf("Voice: speaking %b, speakerID %s (mine: %b)", Boolean.valueOf(isSpeaking), speakerID, Boolean.valueOf(isMine));
                        if (speakerID != null && !isMine && session2.setSpeakerSpeaking(speakerID, isSpeaking)) {
                            updateSessionState(session2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (type == vx_event_type.evt_media_stream_updated && (mediaStreamUpdated = VxClientProxy.vx_message_base_t2vx_evt_media_stream_updated_t(vxEvent.getMessage())) != null) {
                vx_session_media_state state = mediaStreamUpdated.getState();
                Debug.Printf("Voice: media stream updated, state %s", state);
                if (state == vx_session_media_state.session_media_ringing) {
                    VoiceSession voiceSession = this.voiceSessions.get(mediaStreamUpdated.getSession_handle());
                    if (voiceSession != null && voiceSession.isIncoming() && (agentUUID = voiceSession.getVoiceChannelInfo().getAgentUUID()) != null && this.connectedMessenger != null) {
                        if (voiceSession.setState(VoiceChatInfo.VoiceChatState.Ringing)) {
                            updateSessionState(voiceSession);
                        }
                        VoicePluginMessenger.sendMessage(this.connectedMessenger, VoicePluginMessageType.VoiceRinging, new VoiceRinging(voiceSession.getHandle(), voiceSession.getVoiceChannelInfo(), agentUUID), this.incomingMessengerRef.get());
                        return;
                    }
                    return;
                }
                if (state == vx_session_media_state.session_media_connected) {
                    VoiceSession voiceSession2 = this.voiceSessions.get(mediaStreamUpdated.getSession_handle());
                    if (voiceSession2 != null) {
                        if (voiceSession2.setState(VoiceChatInfo.VoiceChatState.Active)) {
                            updateSessionState(voiceSession2);
                        }
                        if (!voiceSession2.getVoiceChannelInfo().isConference) {
                            setLocalMicEnabled(true);
                        }
                        setAudioVoiceMode(true);
                        return;
                    }
                    return;
                }
                if (state == vx_session_media_state.session_media_disconnected) {
                    setAudioVoiceMode(false);
                }
            }
        }
    }

    private void setAudioVoiceMode(boolean voice) {
        if (voice) {
            this.mainThreadHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.1
                @Override // java.lang.Runnable
                public void run() {
                    if (VivoxController.this.audioManager != null && Build.VERSION.SDK_INT >= 11) {
                        try {
                            VivoxController.this.audioManager.setMode(3);
                        } catch (Exception e) {
                            Debug.Warning(e);
                        }
                    }
                    VoiceService serviceInstance = VoiceService.getServiceInstance();
                    if (serviceInstance != null) {
                        serviceInstance.listenForVolumeChanges(true);
                    }
                }
            });
            if (this.bluetoothScoState == 1) {
                setBluetoothEnable(true);
                return;
            } else {
                tryStartingBluetooth();
                return;
            }
        }
        this.mainThreadHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.2
            @Override // java.lang.Runnable
            public void run() {
                if (VivoxController.this.audioManager != null && Build.VERSION.SDK_INT >= 11) {
                    try {
                        VivoxController.this.audioManager.setBluetoothScoOn(false);
                    } catch (Exception e) {
                        Debug.Warning(e);
                    }
                    try {
                        VivoxController.this.audioManager.setSpeakerphoneOn(false);
                        VivoxController.this.audioManager.setMode(0);
                    } catch (Exception e2) {
                        Debug.Warning(e2);
                    }
                }
                VoiceService serviceInstance = VoiceService.getServiceInstance();
                if (serviceInstance != null) {
                    serviceInstance.listenForVolumeChanges(false);
                    serviceInstance.updateAudioProperties();
                }
            }
        });
    }

    private void updateSessionState(VoiceSession session) {
        if (this.connectedMessenger != null) {
            VoiceChatInfo voiceChatInfo = session.getVoiceChatInfo();
            Debug.Printf("Voice: Updating session state: %s", voiceChatInfo);
            VoicePluginMessenger.sendMessage(this.connectedMessenger, VoicePluginMessageType.VoiceChannelStatus, new VoiceChannelStatus(session.getVoiceChannelInfo(), voiceChatInfo, null), this.incomingMessengerRef.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAllSessions() {
        ImmutableList<VoiceSession> activeSessions = ImmutableList.copyOf((Collection) this.voiceSessions.values());
        UnmodifiableIterator<VoiceSession> it = activeSessions.iterator();
        while (it.hasNext()) {
            VoiceSession session = it.next();
            session.dispose();
        }
    }

    public void Login(final VoiceLoginInfo voiceLoginInfo, final Messenger replyTo) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Debug.Printf("Voice: Logging in.", new Object[0]);
                    if (VivoxController.this.voiceAccountConnection != null && !Objects.equal(voiceLoginInfo, VivoxController.this.voiceAccountConnection.getVoiceLoginInfo())) {
                        VivoxController.this.closeAllSessions();
                        VivoxController.this.voiceAccountConnection.dispose();
                        VivoxController.this.voiceAccountConnection = null;
                    }
                    if (VivoxController.this.voiceConnector != null && !Objects.equal(voiceLoginInfo.voiceAccountServerName, VivoxController.this.voiceConnector.getVoiceAccountServerName())) {
                        VivoxController.this.closeAllSessions();
                        if (VivoxController.this.voiceAccountConnection != null) {
                            VivoxController.this.voiceAccountConnection.dispose();
                            VivoxController.this.voiceAccountConnection = null;
                        }
                        VivoxController.this.voiceConnector.dispose();
                        VivoxController.this.voiceConnector = null;
                    }
                    if (VivoxController.this.voiceConnector == null) {
                        Debug.Printf("Voice: Creating voice connector.", new Object[0]);
                        VivoxController.this.voiceConnector = new VoiceConnector(VivoxController.this.messageController, voiceLoginInfo.voiceAccountServerName);
                        Debug.Printf("Voice: Voice connector created.", new Object[0]);
                    }
                    VivoxController.this.voiceConnector.setMuteLocalMic(true);
                    VivoxController.this.localMicEnabled = false;
                    if (VivoxController.this.voiceAccountConnection == null) {
                        Debug.Printf("Voice: Creating voice account connection.", new Object[0]);
                        VivoxController.this.voiceAccountConnection = VivoxController.this.voiceConnector.createAccountConnection(voiceLoginInfo);
                        Debug.Printf("Voice: Voice account connection created.", new Object[0]);
                    }
                    VivoxController.this.connectedMessenger = replyTo;
                    VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceLoginStatus, new VoiceLoginStatus(voiceLoginInfo, true, null), null);
                } catch (VoiceException e) {
                    Debug.Warning(e);
                    VivoxController.this.connectedMessenger = null;
                    VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceLoginStatus, new VoiceLoginStatus(voiceLoginInfo, false, e.getMessage()), null);
                }
            }
        });
    }

    public void ConnectChannel(final VoiceChannelInfo voiceChannelInfo, @Nullable final String channelCredentials, final Messenger replyTo) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (VivoxController.this.voiceAccountConnection == null) {
                        throw new VoiceException("Not logged in");
                    }
                    List<VoiceSession> otherSessions = new ArrayList<>();
                    VoiceSession existingSession = null;
                    for (VoiceSession session : VivoxController.this.voiceSessions.values()) {
                        if (session.getVoiceChannelInfo().equals(voiceChannelInfo)) {
                            existingSession = session;
                        } else {
                            otherSessions.add(session);
                        }
                    }
                    for (VoiceSession otherSession : otherSessions) {
                        otherSession.mediaDisconnect(vx_termination_status.termination_status_none);
                        otherSession.dispose();
                    }
                    if (existingSession == null) {
                        VivoxController.this.outgoingRequests.put(voiceChannelInfo.voiceChannelURI, voiceChannelInfo);
                        VivoxController.this.voiceAccountConnection.createVoiceSession(voiceChannelInfo, channelCredentials);
                    }
                } catch (VoiceException e) {
                    VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceChannelStatus, new VoiceChannelStatus(voiceChannelInfo, VoiceChatInfo.empty(), e.getMessage()), null);
                }
            }
        });
    }

    public void Set3DPosition(final VoiceSet3DPosition message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.5
            @Override // java.lang.Runnable
            public void run() {
                for (VoiceSession session : VivoxController.this.voiceSessions.values()) {
                    VoiceChannelInfo voiceChannelInfo = session.getVoiceChannelInfo();
                    if (voiceChannelInfo.isSpatial && Objects.equal(voiceChannelInfo, message.voiceChannelInfo)) {
                        session.set3DPosition(message.speakerPosition, message.listenerPosition);
                    }
                }
            }
        });
    }

    public void RejectCall(final VoiceRejectCall message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.6
            @Override // java.lang.Runnable
            public void run() {
                Debug.Printf("Voice: requested to reject session with handle %s", message.sessionHandle);
                VoiceSession session = (VoiceSession) VivoxController.this.voiceSessions.get(message.sessionHandle);
                if (session != null) {
                    Debug.Printf("Voice: terminating session", new Object[0]);
                    session.mediaDisconnect(vx_termination_status.termination_status_busy);
                } else {
                    Debug.Printf("Voice: no session to terminate", new Object[0]);
                }
            }
        });
    }

    public void AcceptCall(final VoiceAcceptCall message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.7
            @Override // java.lang.Runnable
            public void run() {
                VoiceSession session = null;
                if (message.sessionHandle != null) {
                    Debug.Printf("Voice: trying to accept session with handle %s", message.sessionHandle);
                    session = (VoiceSession) VivoxController.this.voiceSessions.get(message.sessionHandle);
                } else {
                    Debug.Printf("Voice: trying to accept session with uri %s", message.voiceChannelInfo.voiceChannelURI);
                    for (VoiceSession s : VivoxController.this.voiceSessions.values()) {
                        Debug.Printf("Voice: existing session with uri %s", s.getVoiceChannelInfo().voiceChannelURI);
                        if (Objects.equal(s.getVoiceChannelInfo().voiceChannelURI, message.voiceChannelInfo.voiceChannelURI)) {
                            session = s;
                            break;
                        }
                    }
                }
                if (session != null) {
                    Debug.Printf("Voice: accepting session", new Object[0]);
                    session.mediaConnect();
                } else {
                    Debug.Printf("Voice: no session to accept", new Object[0]);
                }
            }
        });
    }

    public void TerminateCall(final VoiceTerminateCall message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.8
            @Override // java.lang.Runnable
            public void run() {
                List<VoiceSession> terminateSessions = new ArrayList<>();
                for (VoiceSession session : VivoxController.this.voiceSessions.values()) {
                    if (Objects.equal(session.getVoiceChannelInfo().voiceChannelURI, message.channelInfo.voiceChannelURI)) {
                        terminateSessions.add(session);
                    }
                }
                for (VoiceSession terminateSession : terminateSessions) {
                    terminateSession.mediaDisconnect(vx_termination_status.termination_status_none);
                    terminateSession.dispose();
                }
                VivoxController.this.setLocalMicEnabled(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocalMicEnabled(boolean enabled) {
        if (this.voiceConnector != null) {
            this.voiceConnector.setMuteLocalMic(!enabled);
            this.localMicEnabled = enabled;
            for (VoiceSession session : this.voiceSessions.values()) {
                if (session.setLocalMicActive(enabled)) {
                    updateSessionState(session);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasActiveSession() {
        for (VoiceSession session : this.voiceSessions.values()) {
            if (session.getState() == VoiceChatInfo.VoiceChatState.Active) {
                return true;
            }
        }
        return false;
    }

    public void EnableVoiceMic(final VoiceEnableMic message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.9
            @Override // java.lang.Runnable
            public void run() {
                if (VivoxController.this.voiceConnector != null) {
                    Debug.Printf("Voice: local mic enabling: %b", Boolean.valueOf(message.enableMic));
                    if (message.enableMic) {
                        if (VivoxController.this.hasActiveSession()) {
                            VivoxController.this.setLocalMicEnabled(true);
                            return;
                        }
                        return;
                    }
                    VivoxController.this.setLocalMicEnabled(false);
                }
            }
        });
    }

    public void Logout(final Messenger replyTo) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.10
            @Override // java.lang.Runnable
            public void run() {
                Debug.Printf("Voice: logging out.", new Object[0]);
                VivoxController.this.setLocalMicEnabled(false);
                if (VivoxController.this.voiceAccountConnection != null) {
                    VivoxController.this.closeAllSessions();
                    VivoxController.this.voiceAccountConnection.dispose();
                    VivoxController.this.voiceAccountConnection = null;
                }
                if (VivoxController.this.voiceConnector != null) {
                    VivoxController.this.voiceConnector.dispose();
                    VivoxController.this.voiceConnector = null;
                }
                Debug.Printf("Voice: logged out.", new Object[0]);
                VoicePluginMessenger.sendMessage(replyTo, VoicePluginMessageType.VoiceLoginStatus, new VoiceLoginStatus(null, false, null), null);
            }
        });
    }

    public void SetAudioProperties(final VoiceSetAudioProperties message) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.11
            @Override // java.lang.Runnable
            public void run() {
                if (VivoxController.this.audioManager != null && message.audioDevice != null && VivoxController.this.hasActiveSession()) {
                    switch (AnonymousClass15.$SwitchMap$com$lumiyaviewer$lumiya$voice$common$model$VoiceAudioDevice[message.audioDevice.ordinal()]) {
                        case 1:
                            try {
                                VivoxController.this.audioManager.setSpeakerphoneOn(false);
                                VivoxController.this.audioManager.setBluetoothScoOn(false);
                            } catch (Exception e) {
                                Debug.Warning(e);
                            }
                            break;
                        case 2:
                            try {
                                VivoxController.this.audioManager.setSpeakerphoneOn(true);
                                VivoxController.this.audioManager.setBluetoothScoOn(false);
                            } catch (Exception e2) {
                                Debug.Warning(e2);
                            }
                            break;
                        case 3:
                            if (VivoxController.this.bluetoothScoState == 1) {
                                VivoxController.this.setBluetoothEnable(true);
                            } else {
                                VivoxController.this.tryStartingBluetooth();
                            }
                            break;
                    }
                }
                VoiceService serviceInstance = VoiceService.getServiceInstance();
                if (serviceInstance != null) {
                    if (message.speakerVolumeValid) {
                        serviceInstance.setVolume(message.speakerVolume);
                    }
                    serviceInstance.updateAudioProperties();
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.lumiyaviewer.lumiya.voice.VivoxController$15, reason: invalid class name */
    static /* synthetic */ class AnonymousClass15 {
        static final /* synthetic */ int[] $SwitchMap$com$lumiyaviewer$lumiya$voice$common$model$VoiceAudioDevice = new int[VoiceAudioDevice.values().length];

        static {
            try {
                $SwitchMap$com$lumiyaviewer$lumiya$voice$common$model$VoiceAudioDevice[VoiceAudioDevice.Default.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$lumiyaviewer$lumiya$voice$common$model$VoiceAudioDevice[VoiceAudioDevice.Loudspeaker.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$lumiyaviewer$lumiya$voice$common$model$VoiceAudioDevice[VoiceAudioDevice.Bluetooth.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    void onBluetoothScoStateChanged(final int state) {
        this.controllerHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.12
            @Override // java.lang.Runnable
            public void run() {
                VivoxController.this.bluetoothScoState = state;
                if (VivoxController.this.bluetoothScoState == 1 && VivoxController.this.audioManager != null && VivoxController.this.hasActiveSession()) {
                    VivoxController.this.setBluetoothEnable(true);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBluetoothEnable(final boolean enable) {
        this.mainThreadHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.13
            @Override // java.lang.Runnable
            public void run() {
                try {
                    VivoxController.this.audioManager.setBluetoothScoOn(enable);
                } catch (Exception e) {
                    Debug.Warning(e);
                }
                VoiceService serviceInstance = VoiceService.getServiceInstance();
                if (serviceInstance != null) {
                    serviceInstance.updateAudioProperties();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryStartingBluetooth() {
        this.mainThreadHandler.post(new Runnable() { // from class: com.lumiyaviewer.lumiya.voice.VivoxController.14
            @Override // java.lang.Runnable
            public void run() {
                try {
                    VivoxController.this.audioManager.startBluetoothSco();
                } catch (Exception e) {
                    Debug.Warning(e);
                }
                VoiceService serviceInstance = VoiceService.getServiceInstance();
                if (serviceInstance != null) {
                    serviceInstance.updateAudioProperties();
                }
            }
        });
    }
}
