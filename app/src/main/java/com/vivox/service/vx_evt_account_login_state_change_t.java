package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_account_login_state_change_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_account_login_state_change_t() {
        this(VxClientProxyJNI.new_vx_evt_account_login_state_change_t(), true);
    }

    protected vx_evt_account_login_state_change_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_account_login_state_change_t com_vivox_service_vx_evt_account_login_state_change_t) {
        if (com_vivox_service_vx_evt_account_login_state_change_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_account_login_state_change_t.swigCPtr;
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
        return VxClientProxyJNI.vx_evt_account_login_state_change_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_account_login_state_change_t_base_get = VxClientProxyJNI.vx_evt_account_login_state_change_t_base_get(this.swigCPtr, this);
        if (vx_evt_account_login_state_change_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_account_login_state_change_t_base_get, false);
    }

    public String getCookie() {
        return VxClientProxyJNI.vx_evt_account_login_state_change_t_cookie_get(this.swigCPtr, this);
    }

    public vx_login_state_change_state getState() {
        return vx_login_state_change_state.swigToEnum(VxClientProxyJNI.vx_evt_account_login_state_change_t_state_get(this.swigCPtr, this));
    }

    public int getStatus_code() {
        return VxClientProxyJNI.vx_evt_account_login_state_change_t_status_code_get(this.swigCPtr, this);
    }

    public String getStatus_string() {
        return VxClientProxyJNI.vx_evt_account_login_state_change_t_status_string_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_void getVcookie() {
        long vx_evt_account_login_state_change_t_vcookie_get = VxClientProxyJNI.vx_evt_account_login_state_change_t_vcookie_get(this.swigCPtr, this);
        if (vx_evt_account_login_state_change_t_vcookie_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(vx_evt_account_login_state_change_t_vcookie_get, false);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setCookie(String str) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_cookie_set(this.swigCPtr, this, str);
    }

    public void setState(vx_login_state_change_state com_vivox_service_vx_login_state_change_state) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_state_set(this.swigCPtr, this, com_vivox_service_vx_login_state_change_state.swigValue());
    }

    public void setStatus_code(int i) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_status_code_set(this.swigCPtr, this, i);
    }

    public void setStatus_string(String str) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_status_string_set(this.swigCPtr, this, str);
    }

    public void setVcookie(SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_evt_account_login_state_change_t_vcookie_set(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }
}
