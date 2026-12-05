package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_channel_get_banned_users_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_channel_get_banned_users_t() {
        this(VxClientProxyJNI.new_vx_resp_channel_get_banned_users_t(), true);
    }

    protected vx_resp_channel_get_banned_users_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_channel_get_banned_users_t com_vivox_service_vx_resp_channel_get_banned_users_t) {
        if (com_vivox_service_vx_resp_channel_get_banned_users_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_channel_get_banned_users_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public SWIGTYPE_p_p_vx_participant getBanned_users() {
        long vx_resp_channel_get_banned_users_t_banned_users_get = VxClientProxyJNI.vx_resp_channel_get_banned_users_t_banned_users_get(this.swigCPtr, this);
        if (vx_resp_channel_get_banned_users_t_banned_users_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_participant(vx_resp_channel_get_banned_users_t_banned_users_get, false);
    }

    public int getBanned_users_count() {
        return VxClientProxyJNI.vx_resp_channel_get_banned_users_t_banned_users_count_get(this.swigCPtr, this);
    }

    public vx_resp_base_t getBase() {
        long vx_resp_channel_get_banned_users_t_base_get = VxClientProxyJNI.vx_resp_channel_get_banned_users_t_base_get(this.swigCPtr, this);
        if (vx_resp_channel_get_banned_users_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_channel_get_banned_users_t_base_get, false);
    }

    public void setBanned_users(SWIGTYPE_p_p_vx_participant sWIGTYPE_p_p_vx_participant) {
        VxClientProxyJNI.vx_resp_channel_get_banned_users_t_banned_users_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_participant.getCPtr(sWIGTYPE_p_p_vx_participant));
    }

    public void setBanned_users_count(int i) {
        VxClientProxyJNI.vx_resp_channel_get_banned_users_t_banned_users_count_set(this.swigCPtr, this, i);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_channel_get_banned_users_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }
}
