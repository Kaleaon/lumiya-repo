package com.lumiyaviewer.lumiya.voice.voicecon;

import com.lumiyaviewer.lumiya.voice.Debug;
import com.lumiyaviewer.lumiya.voice.VivoxMessageController;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceChannelInfo;
import com.lumiyaviewer.lumiya.voice.common.model.VoiceLoginInfo;
import com.vivox.service.VxClientProxy;
import com.vivox.service.vx_buddy_management_mode;
import com.vivox.service.vx_password_hash_algorithm_t;
import com.vivox.service.vx_req_account_login_t;
import com.vivox.service.vx_req_account_logout_t;
import com.vivox.service.vx_req_session_create_t;
import com.vivox.service.vx_resp_account_login_t;
import com.vivox.service.vx_resp_base_t;
import com.vivox.service.vx_resp_session_create_t;
import com.vivox.service.vx_session_answer_mode;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class VoiceAccountConnection {
    private boolean disposed = false;
    private final String handle;
    private final VivoxMessageController messageController;
    private final VoiceLoginInfo voiceLoginInfo;

    public VoiceAccountConnection(VivoxMessageController messageController, VoiceConnector voiceConnector, VoiceLoginInfo voiceLoginInfo) throws VoiceException {
        this.messageController = messageController;
        this.voiceLoginInfo = voiceLoginInfo;
        vx_req_account_login_t req = new vx_req_account_login_t();
        req.setAcct_mgmt_server(voiceLoginInfo.voiceAccountServerName);
        req.setConnector_handle(voiceConnector.getHandle());
        req.setAcct_name(voiceLoginInfo.userName);
        req.setAcct_password(voiceLoginInfo.password);
        req.setAnswer_mode(vx_session_answer_mode.mode_verify_answer);
        req.setEnable_buddies_and_presence(0);
        req.setBuddy_management_mode(vx_buddy_management_mode.mode_application);
        req.setParticipant_property_frequency(10);
        Debug.Printf("Voice: sending login request", new Object[0]);
        vx_resp_base_t accountLoginResponse = messageController.sendRequestAndWait(req.getBase());
        if (accountLoginResponse == null) {
            throw new VoiceException("Failed to login");
        }
        Debug.Printf("Voice: got login response %s", accountLoginResponse);
        vx_resp_account_login_t loginResponse = VxClientProxy.vx_message_base_t2vx_resp_account_login_t(accountLoginResponse.getMessage());
        if (loginResponse == null) {
            throw new VoiceException("Failed to login");
        }
        Debug.Printf("Voice: status code %d", Integer.valueOf(loginResponse.getBase().getStatus_code()));
        Debug.Printf("Voice: return code %d", Integer.valueOf(loginResponse.getBase().getReturn_code()));
        Debug.Printf("Voice: status string %s", loginResponse.getBase().getStatus_string());
        Debug.Printf("Voice: ext status %s", loginResponse.getBase().getExtended_status_info());
        String accountHandle = loginResponse.getAccount_handle();
        if (accountHandle == null) {
            throw new VoiceException("Failed to login");
        }
        this.handle = accountHandle;
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            vx_req_account_logout_t req = new vx_req_account_logout_t();
            req.setAccount_handle(this.handle);
            req.setLogout_reason("");
            this.messageController.sendRequestAndWait(req.getBase());
        }
    }

    public String getHandle() {
        return this.handle;
    }

    public VoiceLoginInfo getVoiceLoginInfo() {
        return this.voiceLoginInfo;
    }

    public void createVoiceSession(VoiceChannelInfo channelInfo, @Nullable String channelCredentials) throws VoiceException {
        vx_req_session_create_t createSessionRequest = new vx_req_session_create_t();
        createSessionRequest.setAccount_handle(this.handle);
        if (channelCredentials != null) {
            createSessionRequest.setPassword(channelCredentials);
            createSessionRequest.setPassword_hash_algorithm(vx_password_hash_algorithm_t.password_hash_algorithm_sha1_username_hash);
        }
        createSessionRequest.setUri(channelInfo.voiceChannelURI);
        createSessionRequest.setConnect_audio(1);
        createSessionRequest.setConnect_text(0);
        createSessionRequest.setSession_font_id(0);
        Debug.Printf("Voice: sending session create request", new Object[0]);
        vx_resp_base_t sessionCreateResponse = this.messageController.sendRequestAndWait(createSessionRequest.getBase());
        Debug.Printf("Voice: got session create response: %s", sessionCreateResponse);
        if (sessionCreateResponse == null) {
            throw new VoiceException("Failed to create voice session");
        }
        vx_resp_session_create_t sessionResponse = VxClientProxy.vx_message_base_t2vx_resp_session_create_t(sessionCreateResponse.getMessage());
        if (sessionResponse == null) {
            throw new VoiceException("Failed to create voice session");
        }
        String sessionHandle = sessionResponse.getSession_handle();
        if (sessionHandle == null) {
            throw new VoiceException("Failed to create voice session");
        }
    }
}
