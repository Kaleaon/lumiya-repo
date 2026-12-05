package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_base_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_base_t() {
        this(VxClientProxyJNI.new_vx_resp_base_t(), true);
    }

    public vx_resp_base_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        if (com_vivox_service_vx_resp_base_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_base_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getExtended_status_info() {
        return VxClientProxyJNI.vx_resp_base_t_extended_status_info_get(this.swigCPtr, this);
    }

    public vx_message_base_t getMessage() {
        long vx_resp_base_t_message_get = VxClientProxyJNI.vx_resp_base_t_message_get(this.swigCPtr, this);
        if (vx_resp_base_t_message_get == 0) {
            return null;
        }
        return new vx_message_base_t(vx_resp_base_t_message_get, false);
    }

    public vx_req_base_t getRequest() {
        long vx_resp_base_t_request_get = VxClientProxyJNI.vx_resp_base_t_request_get(this.swigCPtr, this);
        if (vx_resp_base_t_request_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_resp_base_t_request_get, false);
    }

    public int getReturn_code() {
        return VxClientProxyJNI.vx_resp_base_t_return_code_get(this.swigCPtr, this);
    }

    public int getStatus_code() {
        return VxClientProxyJNI.vx_resp_base_t_status_code_get(this.swigCPtr, this);
    }

    public String getStatus_string() {
        return VxClientProxyJNI.vx_resp_base_t_status_string_get(this.swigCPtr, this);
    }

    public vx_response_type getType() {
        return vx_response_type.swigToEnum(VxClientProxyJNI.vx_resp_base_t_type_get(this.swigCPtr, this));
    }

    public void setExtended_status_info(String str) {
        VxClientProxyJNI.vx_resp_base_t_extended_status_info_set(this.swigCPtr, this, str);
    }

    public void setMessage(vx_message_base_t com_vivox_service_vx_message_base_t) {
        VxClientProxyJNI.vx_resp_base_t_message_set(this.swigCPtr, this, vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
    }

    public void setRequest(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_resp_base_t_request_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setReturn_code(int i) {
        VxClientProxyJNI.vx_resp_base_t_return_code_set(this.swigCPtr, this, i);
    }

    public void setStatus_code(int i) {
        VxClientProxyJNI.vx_resp_base_t_status_code_set(this.swigCPtr, this, i);
    }

    public void setStatus_string(String str) {
        VxClientProxyJNI.vx_resp_base_t_status_string_set(this.swigCPtr, this, str);
    }

    public void setType(vx_response_type com_vivox_service_vx_response_type) {
        VxClientProxyJNI.vx_resp_base_t_type_set(this.swigCPtr, this, com_vivox_service_vx_response_type.swigValue());
    }
}
