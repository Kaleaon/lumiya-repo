package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_session_media_disconnect_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_session_media_disconnect_t() {
        this(VxClientProxyJNI.new_vx_req_session_media_disconnect_t(), true);
    }

    protected vx_req_session_media_disconnect_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_session_media_disconnect_t com_vivox_service_vx_req_session_media_disconnect_t) {
        if (com_vivox_service_vx_req_session_media_disconnect_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_session_media_disconnect_t.swigCPtr;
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
        long vx_req_session_media_disconnect_t_base_get = VxClientProxyJNI.vx_req_session_media_disconnect_t_base_get(this.swigCPtr, this);
        if (vx_req_session_media_disconnect_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_session_media_disconnect_t_base_get, false);
    }

    public vx_media_type getMedia() {
        return vx_media_type.swigToEnum(VxClientProxyJNI.vx_req_session_media_disconnect_t_media_get(this.swigCPtr, this));
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_req_session_media_disconnect_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_req_session_media_disconnect_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public vx_termination_status getTermination_status() {
        return vx_termination_status.swigToEnum(VxClientProxyJNI.vx_req_session_media_disconnect_t_termination_status_get(this.swigCPtr, this));
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_session_media_disconnect_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setMedia(vx_media_type com_vivox_service_vx_media_type) {
        VxClientProxyJNI.vx_req_session_media_disconnect_t_media_set(this.swigCPtr, this, com_vivox_service_vx_media_type.swigValue());
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_req_session_media_disconnect_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_req_session_media_disconnect_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setTermination_status(vx_termination_status com_vivox_service_vx_termination_status) {
        VxClientProxyJNI.vx_req_session_media_disconnect_t_termination_status_set(this.swigCPtr, this, com_vivox_service_vx_termination_status.swigValue());
    }
}
