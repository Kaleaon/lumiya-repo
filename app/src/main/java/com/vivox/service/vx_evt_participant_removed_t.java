package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_participant_removed_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_participant_removed_t() {
        this(VxClientProxyJNI.new_vx_evt_participant_removed_t(), true);
    }

    protected vx_evt_participant_removed_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_participant_removed_t com_vivox_service_vx_evt_participant_removed_t) {
        if (com_vivox_service_vx_evt_participant_removed_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_participant_removed_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getAccount_name() {
        return VxClientProxyJNI.vx_evt_participant_removed_t_account_name_get(this.swigCPtr, this);
    }

    public String getAlias_username() {
        return VxClientProxyJNI.vx_evt_participant_removed_t_alias_username_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_participant_removed_t_base_get = VxClientProxyJNI.vx_evt_participant_removed_t_base_get(this.swigCPtr, this);
        if (vx_evt_participant_removed_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_participant_removed_t_base_get, false);
    }

    public String getParticipant_uri() {
        return VxClientProxyJNI.vx_evt_participant_removed_t_participant_uri_get(this.swigCPtr, this);
    }

    public vx_participant_removed_reason getReason() {
        return vx_participant_removed_reason.swigToEnum(VxClientProxyJNI.vx_evt_participant_removed_t_reason_get(this.swigCPtr, this));
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_evt_participant_removed_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_participant_removed_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public void setAccount_name(String str) {
        VxClientProxyJNI.vx_evt_participant_removed_t_account_name_set(this.swigCPtr, this, str);
    }

    public void setAlias_username(String str) {
        VxClientProxyJNI.vx_evt_participant_removed_t_alias_username_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_participant_removed_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setParticipant_uri(String str) {
        VxClientProxyJNI.vx_evt_participant_removed_t_participant_uri_set(this.swigCPtr, this, str);
    }

    public void setReason(vx_participant_removed_reason com_vivox_service_vx_participant_removed_reason) {
        VxClientProxyJNI.vx_evt_participant_removed_t_reason_set(this.swigCPtr, this, com_vivox_service_vx_participant_removed_reason.swigValue());
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_evt_participant_removed_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_participant_removed_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }
}
