package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_send_message_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_send_message_t() {
        this(VxClientProxyJNI.new_vx_req_account_send_message_t(), true);
    }

    protected vx_req_account_send_message_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_send_message_t com_vivox_service_vx_req_account_send_message_t) {
        if (com_vivox_service_vx_req_account_send_message_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_send_message_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_send_message_t_account_handle_get(this.swigCPtr, this);
    }

    public String getAlias_username() {
        return VxClientProxyJNI.vx_req_account_send_message_t_alias_username_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_send_message_t_base_get = VxClientProxyJNI.vx_req_account_send_message_t_base_get(this.swigCPtr, this);
        if (vx_req_account_send_message_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_send_message_t_base_get, false);
    }

    public String getMessage_body() {
        return VxClientProxyJNI.vx_req_account_send_message_t_message_body_get(this.swigCPtr, this);
    }

    public String getMessage_header() {
        return VxClientProxyJNI.vx_req_account_send_message_t_message_header_get(this.swigCPtr, this);
    }

    public String getUser_uri() {
        return VxClientProxyJNI.vx_req_account_send_message_t_user_uri_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_send_message_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setAlias_username(String str) {
        VxClientProxyJNI.vx_req_account_send_message_t_alias_username_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_send_message_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setMessage_body(String str) {
        VxClientProxyJNI.vx_req_account_send_message_t_message_body_set(this.swigCPtr, this, str);
    }

    public void setMessage_header(String str) {
        VxClientProxyJNI.vx_req_account_send_message_t_message_header_set(this.swigCPtr, this, str);
    }

    public void setUser_uri(String str) {
        VxClientProxyJNI.vx_req_account_send_message_t_user_uri_set(this.swigCPtr, this, str);
    }
}
