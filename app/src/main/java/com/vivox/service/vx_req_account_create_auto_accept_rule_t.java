package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_create_auto_accept_rule_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_create_auto_accept_rule_t() {
        this(VxClientProxyJNI.new_vx_req_account_create_auto_accept_rule_t(), true);
    }

    protected vx_req_account_create_auto_accept_rule_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_create_auto_accept_rule_t com_vivox_service_vx_req_account_create_auto_accept_rule_t) {
        if (com_vivox_service_vx_req_account_create_auto_accept_rule_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_create_auto_accept_rule_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_account_handle_get(this.swigCPtr, this);
    }

    public String getAuto_accept_mask() {
        return VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_accept_mask_get(this.swigCPtr, this);
    }

    public String getAuto_accept_nickname() {
        return VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_accept_nickname_get(this.swigCPtr, this);
    }

    public int getAuto_add_as_buddy() {
        return VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_add_as_buddy_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_create_auto_accept_rule_t_base_get = VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_base_get(this.swigCPtr, this);
        if (vx_req_account_create_auto_accept_rule_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_create_auto_accept_rule_t_base_get, false);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setAuto_accept_mask(String str) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_accept_mask_set(this.swigCPtr, this, str);
    }

    public void setAuto_accept_nickname(String str) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_accept_nickname_set(this.swigCPtr, this, str);
    }

    public void setAuto_add_as_buddy(int i) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_auto_add_as_buddy_set(this.swigCPtr, this, i);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_create_auto_accept_rule_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }
}
