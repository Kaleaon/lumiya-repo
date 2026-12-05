package com.lumiyaviewer.lumiya.voice.voicecon;

import com.lumiyaviewer.lumiya.voice.Debug;
import com.lumiyaviewer.lumiya.voice.VivoxMessageController;
import com.lumiyaviewer.lumiya.voice.common.model.Voice3DPosition;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceChannelInfo;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceChatInfo;
import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_evt_session_added_t;
import com.vivox.service.vx_req_session_media_connect_t;
import com.vivox.service.vx_req_session_media_disconnect_t;
import com.vivox.service.vx_req_session_set_3d_position_t;
import com.vivox.service.vx_req_session_terminate_t;
import com.vivox.service.vx_termination_status;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VoiceSession {
    private final String handle;
    private final boolean isIncoming;
    private final VivoxMessageController messageController;
    private final String sessionGroupHandle;
    private final VoiceChannelInfo voiceChannelInfo;
    private boolean disposed = false;
    private final Object stateLock = new Object();
    private VoiceChatInfo.VoiceChatState previousState = VoiceChatInfo.VoiceChatState.Connecting;
    private VoiceChatInfo.VoiceChatState state = VoiceChatInfo.VoiceChatState.Connecting;
    private final Set<UUID> speakers = new HashSet();
    private boolean localMicActive = false;

    public VoiceSession(VivoxMessageController messageController, vx_evt_session_added_t addedSession, @Nullable VoiceChannelInfo voiceChannelInfo) {
        this.messageController = messageController;
        this.handle = addedSession.getSession_handle();
        this.sessionGroupHandle = addedSession.getSessiongroup_handle();
        this.voiceChannelInfo = voiceChannelInfo == null ? new VoiceChannelInfo(addedSession.getUri(), false, false) : voiceChannelInfo;
        this.isIncoming = addedSession.getIncoming() != 0;
        Debug.Printf("Voice: created session: %s (uri %s)", this.handle, this.voiceChannelInfo.voiceChannelURI);
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            vx_req_session_terminate_t req = new vx_req_session_terminate_t();
            req.setSession_handle(this.handle);
            this.messageController.sendRequestAndWait(req.getBase());
        }
    }

    public VoiceChannelInfo getVoiceChannelInfo() {
        return this.voiceChannelInfo;
    }

    @Nonnull
    public VoiceChatInfo getVoiceChatInfo() {
        VoiceChatInfo result;
        synchronized (this.stateLock) {
            Debug.Printf("Voice: got session state: %s (%s)", this.state, this);
            if (this.state == VoiceChatInfo.VoiceChatState.None && this.previousState == VoiceChatInfo.VoiceChatState.None) {
                result = VoiceChatInfo.empty();
                Debug.Printf("Voice: returning empty session state", new Object[0]);
            } else {
                UUID activeSpeakerID = null;
                if (!this.speakers.isEmpty()) {
                    Iterator<UUID> it = this.speakers.iterator();
                    if (it.hasNext()) {
                        activeSpeakerID = it.next();
                    }
                }
                result = VoiceChatInfo.create(this.state, this.previousState, this.speakers.size(), activeSpeakerID, this.voiceChannelInfo.isConference, this.localMicActive);
            }
            this.previousState = this.state;
        }
        Debug.Printf("Voice: returning session state: %s", result.state);
        return result;
    }

    public boolean setState(VoiceChatInfo.VoiceChatState state) {
        boolean changed = false;
        synchronized (this.stateLock) {
            if (this.state != state) {
                this.previousState = this.state;
                this.state = state;
                changed = true;
                Debug.Printf("Voice: new session state: %s (%s)", this.state, this);
            }
        }
        return changed;
    }

    public boolean setSpeakerSpeaking(UUID speakerID, boolean isSpeaking) {
        boolean changed;
        synchronized (this.stateLock) {
            try {
                if (isSpeaking) {
                    changed = this.speakers.add(speakerID);
                } else {
                    changed = this.speakers.remove(speakerID);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return changed;
    }

    public boolean setLocalMicActive(boolean localMicActive) {
        boolean changed;
        synchronized (this.stateLock) {
            changed = localMicActive != this.localMicActive;
            this.localMicActive = localMicActive;
        }
        return changed;
    }

    public void set3DPosition(Voice3DPosition speakerPosition, Voice3DPosition listenerPosition) {
        Debug.Printf("Voice: set3D: speaker %s", speakerPosition.toString());
        Debug.Printf("Voice: set3D: listener %s", listenerPosition.toString());
        vx_req_session_set_3d_position_t req = new vx_req_session_set_3d_position_t();
        req.setSession_handle(this.handle);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_position_item(req, 0, speakerPosition.position.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_position_item(req, 1, speakerPosition.position.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_position_item(req, 2, speakerPosition.position.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_velocity_item(req, 0, speakerPosition.velocity.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_velocity_item(req, 1, speakerPosition.velocity.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_velocity_item(req, 2, speakerPosition.velocity.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(req, 0, speakerPosition.atOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(req, 1, speakerPosition.atOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_at_orientation_item(req, 2, speakerPosition.atOrientation.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(req, 0, speakerPosition.upOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(req, 1, speakerPosition.upOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_up_orientation_item(req, 2, speakerPosition.upOrientation.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(req, 0, speakerPosition.leftOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(req, 1, speakerPosition.leftOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_speaker_left_orientation_item(req, 2, speakerPosition.leftOrientation.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_position_item(req, 0, listenerPosition.position.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_position_item(req, 1, listenerPosition.position.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_position_item(req, 2, listenerPosition.position.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_velocity_item(req, 0, listenerPosition.velocity.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_velocity_item(req, 1, listenerPosition.velocity.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_velocity_item(req, 2, listenerPosition.velocity.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_at_orientation_item(req, 0, listenerPosition.atOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_at_orientation_item(req, 1, listenerPosition.atOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_at_orientation_item(req, 2, listenerPosition.atOrientation.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_up_orientation_item(req, 0, listenerPosition.upOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_up_orientation_item(req, 1, listenerPosition.upOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_up_orientation_item(req, 2, listenerPosition.upOrientation.z);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_left_orientation_item(req, 0, listenerPosition.leftOrientation.x);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_left_orientation_item(req, 1, listenerPosition.leftOrientation.y);
        VxClientProxy.vx_req_session_set_3d_position_t_set_listener_left_orientation_item(req, 2, listenerPosition.leftOrientation.z);
        this.messageController.sendRequest(req.getBase());
    }

    public void mediaConnect() {
        vx_req_session_media_connect_t req = new vx_req_session_media_connect_t();
        req.setSession_handle(this.handle);
        req.setSessiongroup_handle(this.sessionGroupHandle);
        req.setSession_font_id(0);
        this.messageController.sendRequest(req.getBase());
    }

    public void mediaDisconnect(vx_termination_status terminationStatus) {
        vx_req_session_media_disconnect_t req = new vx_req_session_media_disconnect_t();
        req.setSession_handle(this.handle);
        req.setSessiongroup_handle(this.sessionGroupHandle);
        req.setTermination_status(terminationStatus);
        this.messageController.sendRequest(req.getBase());
    }

    public String getHandle() {
        return this.handle;
    }

    public boolean isIncoming() {
        return this.isIncoming;
    }

    public VoiceChatInfo.VoiceChatState getState() {
        VoiceChatInfo.VoiceChatState state;
        synchronized (this.stateLock) {
            state = this.state;
        }
        return state;
    }
}
