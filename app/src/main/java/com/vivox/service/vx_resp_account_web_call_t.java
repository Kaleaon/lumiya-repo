package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_account_web_call_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_account_web_call_t() {
        this(VxClientProxyJNI.new_vx_resp_account_web_call_t(), true);
    }

    protected vx_resp_account_web_call_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_account_web_call_t com_vivox_service_vx_resp_account_web_call_t) {
        if (com_vivox_service_vx_resp_account_web_call_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_account_web_call_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_resp_base_t getBase() {
        long vx_resp_account_web_call_t_base_get = VxClientProxyJNI.vx_resp_account_web_call_t_base_get(this.swigCPtr, this);
        if (vx_resp_account_web_call_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_account_web_call_t_base_get, false);
    }

    public String getContent() {
        return VxClientProxyJNI.vx_resp_account_web_call_t_content_get(this.swigCPtr, this);
    }

    public int getContent_length() {
        return VxClientProxyJNI.vx_resp_account_web_call_t_content_length_get(this.swigCPtr, this);
    }

    public String getContent_type() {
        return VxClientProxyJNI.vx_resp_account_web_call_t_content_type_get(this.swigCPtr, this);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_account_web_call_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setContent(String str) {
        VxClientProxyJNI.vx_resp_account_web_call_t_content_set(this.swigCPtr, this, str);
    }

    public void setContent_length(int i) {
        VxClientProxyJNI.vx_resp_account_web_call_t_content_length_set(this.swigCPtr, this, i);
    }

    public void setContent_type(String str) {
        VxClientProxyJNI.vx_resp_account_web_call_t_content_type_set(this.swigCPtr, this, str);
    }
}
