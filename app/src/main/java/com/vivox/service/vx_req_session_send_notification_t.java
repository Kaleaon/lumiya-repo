package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_session_send_notification_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_session_send_notification_t() {
        this(VxClientProxyJNI.new_vx_req_session_send_notification_t(), true);
    }

    protected vx_req_session_send_notification_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_session_send_notification_t com_vivox_service_vx_req_session_send_notification_t) {
        if (com_vivox_service_vx_req_session_send_notification_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_session_send_notification_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_req_base_t getBase() {
        long vx_req_session_send_notification_t_base_get = VxClientProxyJNI.vx_req_session_send_notification_t_base_get(this.swigCPtr, this);
        if (vx_req_session_send_notification_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_session_send_notification_t_base_get, false);
    }

    public vx_notification_type getNotification_type() {
        return vx_notification_type.swigToEnum(VxClientProxyJNI.vx_req_session_send_notification_t_notification_type_get(this.swigCPtr, this));
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_req_session_send_notification_t_session_handle_get(this.swigCPtr, this);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_session_send_notification_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setNotification_type(vx_notification_type com_vivox_service_vx_notification_type) {
        VxClientProxyJNI.vx_req_session_send_notification_t_notification_type_set(this.swigCPtr, this, com_vivox_service_vx_notification_type.swigValue());
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_req_session_send_notification_t_session_handle_set(this.swigCPtr, this, str);
    }
}
