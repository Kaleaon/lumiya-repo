package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_session_notification_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_session_notification_t() {
        this(VxClientProxyJNI.new_vx_evt_session_notification_t(), true);
    }

    protected vx_evt_session_notification_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_session_notification_t com_vivox_service_vx_evt_session_notification_t) {
        if (com_vivox_service_vx_evt_session_notification_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_session_notification_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_evt_base_t getBase() {
        long vx_evt_session_notification_t_base_get = VxClientProxyJNI.vx_evt_session_notification_t_base_get(this.swigCPtr, this);
        if (vx_evt_session_notification_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_session_notification_t_base_get, false);
    }

    public vx_notification_type getNotification_type() {
        return vx_notification_type.swigToEnum(VxClientProxyJNI.vx_evt_session_notification_t_notification_type_get(this.swigCPtr, this));
    }

    public String getParticipant_uri() {
        return VxClientProxyJNI.vx_evt_session_notification_t_participant_uri_get(this.swigCPtr, this);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_evt_session_notification_t_session_handle_get(this.swigCPtr, this);
    }

    public vx_session_notification_state getState() {
        return vx_session_notification_state.swigToEnum(VxClientProxyJNI.vx_evt_session_notification_t_state_get(this.swigCPtr, this));
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_session_notification_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setNotification_type(vx_notification_type com_vivox_service_vx_notification_type) {
        VxClientProxyJNI.vx_evt_session_notification_t_notification_type_set(this.swigCPtr, this, com_vivox_service_vx_notification_type.swigValue());
    }

    public void setParticipant_uri(String str) {
        VxClientProxyJNI.vx_evt_session_notification_t_participant_uri_set(this.swigCPtr, this, str);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_evt_session_notification_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setState(vx_session_notification_state com_vivox_service_vx_session_notification_state) {
        VxClientProxyJNI.vx_evt_session_notification_t_state_set(this.swigCPtr, this, com_vivox_service_vx_session_notification_state.swigValue());
    }
}
