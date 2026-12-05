package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_base_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_base_t() {
        this(VxClientProxyJNI.new_vx_req_base_t(), true);
    }

    protected vx_req_base_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_base_t com_vivox_service_vx_req_base_t) {
        if (com_vivox_service_vx_req_base_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_base_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getCookie() {
        return VxClientProxyJNI.vx_req_base_t_cookie_get(this.swigCPtr, this);
    }

    public vx_message_base_t getMessage() {
        long vx_req_base_t_message_get = VxClientProxyJNI.vx_req_base_t_message_get(this.swigCPtr, this);
        if (vx_req_base_t_message_get == 0) {
            return null;
        }
        return new vx_message_base_t(vx_req_base_t_message_get, false);
    }

    public vx_request_type getType() {
        return vx_request_type.swigToEnum(VxClientProxyJNI.vx_req_base_t_type_get(this.swigCPtr, this));
    }

    public SWIGTYPE_p_void getVcookie() {
        long vx_req_base_t_vcookie_get = VxClientProxyJNI.vx_req_base_t_vcookie_get(this.swigCPtr, this);
        if (vx_req_base_t_vcookie_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(vx_req_base_t_vcookie_get, false);
    }

    public void setCookie(String str) {
        VxClientProxyJNI.vx_req_base_t_cookie_set(this.swigCPtr, this, str);
    }

    public void setMessage(vx_message_base_t com_vivox_service_vx_message_base_t) {
        VxClientProxyJNI.vx_req_base_t_message_set(this.swigCPtr, this, vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
    }

    public void setType(vx_request_type com_vivox_service_vx_request_type) {
        VxClientProxyJNI.vx_req_base_t_type_set(this.swigCPtr, this, com_vivox_service_vx_request_type.swigValue());
    }

    public void setVcookie(SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_req_base_t_vcookie_set(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }
}
