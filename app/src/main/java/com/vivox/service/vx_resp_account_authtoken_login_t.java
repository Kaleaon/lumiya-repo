package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_account_authtoken_login_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_account_authtoken_login_t() {
        this(VxClientProxyJNI.new_vx_resp_account_authtoken_login_t(), true);
    }

    protected vx_resp_account_authtoken_login_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_account_authtoken_login_t com_vivox_service_vx_resp_account_authtoken_login_t) {
        if (com_vivox_service_vx_resp_account_authtoken_login_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_account_authtoken_login_t.swigCPtr;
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
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_account_handle_get(this.swigCPtr, this);
    }

    public int getAccount_id() {
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_account_id_get(this.swigCPtr, this);
    }

    public vx_resp_base_t getBase() {
        long vx_resp_account_authtoken_login_t_base_get = VxClientProxyJNI.vx_resp_account_authtoken_login_t_base_get(this.swigCPtr, this);
        if (vx_resp_account_authtoken_login_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_account_authtoken_login_t_base_get, false);
    }

    public String getDisplay_name() {
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_display_name_get(this.swigCPtr, this);
    }

    public int getNum_aliases() {
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_num_aliases_get(this.swigCPtr, this);
    }

    public String getUri() {
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_uri_get(this.swigCPtr, this);
    }

    public String getUser_name() {
        return VxClientProxyJNI.vx_resp_account_authtoken_login_t_user_name_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setAccount_id(int i) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_account_id_set(this.swigCPtr, this, i);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setDisplay_name(String str) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_display_name_set(this.swigCPtr, this, str);
    }

    public void setNum_aliases(int i) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_num_aliases_set(this.swigCPtr, this, i);
    }

    public void setUri(String str) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_uri_set(this.swigCPtr, this, str);
    }

    public void setUser_name(String str) {
        VxClientProxyJNI.vx_resp_account_authtoken_login_t_user_name_set(this.swigCPtr, this, str);
    }
}
