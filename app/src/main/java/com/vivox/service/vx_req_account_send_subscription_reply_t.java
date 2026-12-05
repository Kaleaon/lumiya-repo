package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_send_subscription_reply_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_send_subscription_reply_t() {
        this(VxClientProxyJNI.new_vx_req_account_send_subscription_reply_t(), true);
    }

    protected vx_req_account_send_subscription_reply_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_send_subscription_reply_t com_vivox_service_vx_req_account_send_subscription_reply_t) {
        if (com_vivox_service_vx_req_account_send_subscription_reply_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_send_subscription_reply_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_send_subscription_reply_t_account_handle_get(this.swigCPtr, this);
    }

    public int getAuto_accept() {
        return VxClientProxyJNI.vx_req_account_send_subscription_reply_t_auto_accept_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_send_subscription_reply_t_base_get = VxClientProxyJNI.vx_req_account_send_subscription_reply_t_base_get(this.swigCPtr, this);
        if (vx_req_account_send_subscription_reply_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_send_subscription_reply_t_base_get, false);
    }

    public String getBuddy_uri() {
        return VxClientProxyJNI.vx_req_account_send_subscription_reply_t_buddy_uri_get(this.swigCPtr, this);
    }

    public vx_rule_type getRule_type() {
        return vx_rule_type.swigToEnum(VxClientProxyJNI.vx_req_account_send_subscription_reply_t_rule_type_get(this.swigCPtr, this));
    }

    public String getSubscription_handle() {
        return VxClientProxyJNI.vx_req_account_send_subscription_reply_t_subscription_handle_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setAuto_accept(int i) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_auto_accept_set(this.swigCPtr, this, i);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setBuddy_uri(String str) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_buddy_uri_set(this.swigCPtr, this, str);
    }

    public void setRule_type(vx_rule_type com_vivox_service_vx_rule_type) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_rule_type_set(this.swigCPtr, this, com_vivox_service_vx_rule_type.swigValue());
    }

    public void setSubscription_handle(String str) {
        VxClientProxyJNI.vx_req_account_send_subscription_reply_t_subscription_handle_set(this.swigCPtr, this, str);
    }
}
