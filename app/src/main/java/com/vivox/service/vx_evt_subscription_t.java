package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_subscription_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_subscription_t() {
        this(VxClientProxyJNI.new_vx_evt_subscription_t(), true);
    }

    protected vx_evt_subscription_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_subscription_t com_vivox_service_vx_evt_subscription_t) {
        if (com_vivox_service_vx_evt_subscription_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_subscription_t.swigCPtr;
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
        return VxClientProxyJNI.vx_evt_subscription_t_account_handle_get(this.swigCPtr, this);
    }

    public String getApplication() {
        return VxClientProxyJNI.vx_evt_subscription_t_application_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_subscription_t_base_get = VxClientProxyJNI.vx_evt_subscription_t_base_get(this.swigCPtr, this);
        if (vx_evt_subscription_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_subscription_t_base_get, false);
    }

    public String getBuddy_uri() {
        return VxClientProxyJNI.vx_evt_subscription_t_buddy_uri_get(this.swigCPtr, this);
    }

    public String getDisplayname() {
        return VxClientProxyJNI.vx_evt_subscription_t_displayname_get(this.swigCPtr, this);
    }

    public String getMessage() {
        return VxClientProxyJNI.vx_evt_subscription_t_message_get(this.swigCPtr, this);
    }

    public String getSubscription_handle() {
        return VxClientProxyJNI.vx_evt_subscription_t_subscription_handle_get(this.swigCPtr, this);
    }

    public vx_subscription_type getSubscription_type() {
        return vx_subscription_type.swigToEnum(VxClientProxyJNI.vx_evt_subscription_t_subscription_type_get(this.swigCPtr, this));
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setApplication(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_application_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_subscription_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setBuddy_uri(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_buddy_uri_set(this.swigCPtr, this, str);
    }

    public void setDisplayname(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_displayname_set(this.swigCPtr, this, str);
    }

    public void setMessage(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_message_set(this.swigCPtr, this, str);
    }

    public void setSubscription_handle(String str) {
        VxClientProxyJNI.vx_evt_subscription_t_subscription_handle_set(this.swigCPtr, this, str);
    }

    public void setSubscription_type(vx_subscription_type com_vivox_service_vx_subscription_type) {
        VxClientProxyJNI.vx_evt_subscription_t_subscription_type_set(this.swigCPtr, this, com_vivox_service_vx_subscription_type.swigValue());
    }
}
