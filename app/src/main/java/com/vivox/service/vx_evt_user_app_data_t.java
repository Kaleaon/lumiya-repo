package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_user_app_data_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_user_app_data_t() {
        this(VxClientProxyJNI.new_vx_evt_user_app_data_t(), true);
    }

    protected vx_evt_user_app_data_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_user_app_data_t com_vivox_service_vx_evt_user_app_data_t) {
        if (com_vivox_service_vx_evt_user_app_data_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_user_app_data_t.swigCPtr;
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
        return VxClientProxyJNI.vx_evt_user_app_data_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_user_app_data_t_base_get = VxClientProxyJNI.vx_evt_user_app_data_t_base_get(this.swigCPtr, this);
        if (vx_evt_user_app_data_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_user_app_data_t_base_get, false);
    }

    public String getContent() {
        return VxClientProxyJNI.vx_evt_user_app_data_t_content_get(this.swigCPtr, this);
    }

    public String getContent_type() {
        return VxClientProxyJNI.vx_evt_user_app_data_t_content_type_get(this.swigCPtr, this);
    }

    public String getFrom_uri() {
        return VxClientProxyJNI.vx_evt_user_app_data_t_from_uri_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_evt_user_app_data_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_user_app_data_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setContent(String str) {
        VxClientProxyJNI.vx_evt_user_app_data_t_content_set(this.swigCPtr, this, str);
    }

    public void setContent_type(String str) {
        VxClientProxyJNI.vx_evt_user_app_data_t_content_type_set(this.swigCPtr, this, str);
    }

    public void setFrom_uri(String str) {
        VxClientProxyJNI.vx_evt_user_app_data_t_from_uri_set(this.swigCPtr, this, str);
    }
}
