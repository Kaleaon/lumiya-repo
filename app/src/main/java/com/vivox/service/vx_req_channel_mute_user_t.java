package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_channel_mute_user_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_channel_mute_user_t() {
        this(VxClientProxyJNI.new_vx_req_channel_mute_user_t(), true);
    }

    protected vx_req_channel_mute_user_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_channel_mute_user_t com_vivox_service_vx_req_channel_mute_user_t) {
        if (com_vivox_service_vx_req_channel_mute_user_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_channel_mute_user_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getAccount_handle() {
        return VxClientProxyJNI.vx_req_channel_mute_user_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_channel_mute_user_t_base_get = VxClientProxyJNI.vx_req_channel_mute_user_t_base_get(this.swigCPtr, this);
        if (vx_req_channel_mute_user_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_channel_mute_user_t_base_get, false);
    }

    public String getChannel_name() {
        return VxClientProxyJNI.vx_req_channel_mute_user_t_channel_name_get(this.swigCPtr, this);
    }

    public String getChannel_uri() {
        return VxClientProxyJNI.vx_req_channel_mute_user_t_channel_uri_get(this.swigCPtr, this);
    }

    public String getParticipant_uri() {
        return VxClientProxyJNI.vx_req_channel_mute_user_t_participant_uri_get(this.swigCPtr, this);
    }

    public vx_mute_scope getScope() {
        return vx_mute_scope.swigToEnum(VxClientProxyJNI.vx_req_channel_mute_user_t_scope_get(this.swigCPtr, this));
    }

    public int getSet_muted() {
        return VxClientProxyJNI.vx_req_channel_mute_user_t_set_muted_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setChannel_name(String str) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_channel_name_set(this.swigCPtr, this, str);
    }

    public void setChannel_uri(String str) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_channel_uri_set(this.swigCPtr, this, str);
    }

    public void setParticipant_uri(String str) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_participant_uri_set(this.swigCPtr, this, str);
    }

    public void setScope(vx_mute_scope com_vivox_service_vx_mute_scope) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_scope_set(this.swigCPtr, this, com_vivox_service_vx_mute_scope.swigValue());
    }

    public void setSet_muted(int i) {
        VxClientProxyJNI.vx_req_channel_mute_user_t_set_muted_set(this.swigCPtr, this, i);
    }
}
