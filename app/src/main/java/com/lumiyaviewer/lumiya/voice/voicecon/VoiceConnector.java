package com.lumiyaviewer.lumiya.voice.voicecon;

import com.google.common.logging.nano.Vr;
import com.lumiyaviewer.lumiya.voice.Debug;
import com.lumiyaviewer.lumiya.voice.VivoxMessageController;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceLoginInfo;
import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_connector_mode;
import com.vivox.service.vx_req_connector_create_t;
import com.vivox.service.vx_req_connector_initiate_shutdown_t;
import com.vivox.service.vx_req_connector_mute_local_mic_t;
import com.vivox.service.vx_req_connector_mute_local_speaker_t;
import com.vivox.service.vx_req_connector_set_local_mic_volume_t;
import com.vivox.service.vx_req_connector_set_local_speaker_volume_t;
import com.vivox.service.vx_resp_base_t;
import com.vivox.service.vx_resp_connector_create_t;
import com.vivox.service.vx_session_handle_type;

/* JADX INFO: loaded from: classes2.dex */
public class VoiceConnector {
    private boolean disposed = false;
    private final String handle;
    private final VivoxMessageController messageController;
    private final String voiceAccountServerName;

    public VoiceConnector(VivoxMessageController messageController, String voiceAccountServerName) throws VoiceException {
        this.messageController = messageController;
        this.voiceAccountServerName = voiceAccountServerName;
        vx_req_connector_create_t req = new vx_req_connector_create_t();
        req.setMode(vx_connector_mode.connector_mode_normal);
        req.setAcct_mgmt_server(voiceAccountServerName);
        req.setMinimum_port(Vr.VREvent.EventType.VRHOME_SETUP_STEP_START);
        req.setMaximum_port(65000);
        req.setClient_name("V2 SDK");
        req.setSession_handle_type(vx_session_handle_type.session_handle_type_legacy);
        req.setApplication("");
        req.setMax_calls(12);
        vx_resp_base_t response = messageController.sendRequestAndWait(req.getBase());
        if (response == null) {
            throw new VoiceException("Failed to create voice connector");
        }
        vx_resp_connector_create_t connectorResponse = VxClientProxy.vx_message_base_t2vx_resp_connector_create_t(response.getMessage());
        if (connectorResponse == null) {
            throw new VoiceException("Failed to create voice connector");
        }
        Debug.Printf("Voice: status code %d", Integer.valueOf(connectorResponse.getBase().getStatus_code()));
        Debug.Printf("Voice: return code %d", Integer.valueOf(connectorResponse.getBase().getReturn_code()));
        Debug.Printf("Voice: status string %s", connectorResponse.getBase().getStatus_string());
        Debug.Printf("Voice: ext status %s", connectorResponse.getBase().getExtended_status_info());
        String connectorHandle = connectorResponse.getConnector_handle();
        Debug.Printf("Voice: got connector handle '%s'", connectorHandle);
        if (connectorHandle == null) {
            throw new VoiceException("Failed to create voice connector");
        }
        this.handle = connectorHandle;
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            vx_req_connector_initiate_shutdown_t req = new vx_req_connector_initiate_shutdown_t();
            req.setConnector_handle(this.handle);
            req.setClient_name("V2 SDK");
            this.messageController.sendRequestAndWait(req.getBase());
        }
    }

    public String getHandle() {
        return this.handle;
    }

    public String getVoiceAccountServerName() {
        return this.voiceAccountServerName;
    }

    public VoiceAccountConnection createAccountConnection(VoiceLoginInfo voiceLoginInfo) throws VoiceException {
        return new VoiceAccountConnection(this.messageController, this, voiceLoginInfo);
    }

    public void setMuteLocalSpeaker(boolean mute) {
        vx_req_connector_mute_local_speaker_t req = new vx_req_connector_mute_local_speaker_t();
        req.setConnector_handle(this.handle);
        req.setMute_level(mute ? 1 : 0);
        this.messageController.sendRequest(req.getBase());
    }

    public void setMuteLocalMic(boolean mute) {
        vx_req_connector_mute_local_mic_t req = new vx_req_connector_mute_local_mic_t();
        req.setConnector_handle(this.handle);
        req.setMute_level(mute ? 1 : 0);
        this.messageController.sendRequest(req.getBase());
    }

    public void setLocalSpeakerVolume(int volume) {
        vx_req_connector_set_local_speaker_volume_t req = new vx_req_connector_set_local_speaker_volume_t();
        req.setConnector_handle(this.handle);
        req.setVolume(volume);
        this.messageController.sendRequest(req.getBase());
    }

    public void setLocalMicVolume(int volume) {
        vx_req_connector_set_local_mic_volume_t req = new vx_req_connector_set_local_mic_volume_t();
        req.setConnector_handle(this.handle);
        req.setVolume(volume);
        this.messageController.sendRequest(req.getBase());
    }
}
