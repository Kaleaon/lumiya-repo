package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_buddy_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_buddy_t() {
        this(VxClientProxyJNI.new_vx_buddy_t(), true);
    }

    protected vx_buddy_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_buddy_t com_vivox_service_vx_buddy_t) {
        if (com_vivox_service_vx_buddy_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_buddy_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0 && this.swigCMemOwn) {
            this.swigCMemOwn = false;
            VxClientProxyJNI.delete_vx_buddy_t(this.swigCPtr);
        }
        this.swigCPtr = 0L;
    }

    protected void finalize() {
        delete();
    }

    public int getAccount_id() {
        return VxClientProxyJNI.vx_buddy_t_account_id_get(this.swigCPtr, this);
    }

    public String getAccount_name() {
        return VxClientProxyJNI.vx_buddy_t_account_name_get(this.swigCPtr, this);
    }

    public String getBuddy_data() {
        return VxClientProxyJNI.vx_buddy_t_buddy_data_get(this.swigCPtr, this);
    }

    public String getBuddy_uri() {
        return VxClientProxyJNI.vx_buddy_t_buddy_uri_get(this.swigCPtr, this);
    }

    public String getDisplay_name() {
        return VxClientProxyJNI.vx_buddy_t_display_name_get(this.swigCPtr, this);
    }

    public int getParent_group_id() {
        return VxClientProxyJNI.vx_buddy_t_parent_group_id_get(this.swigCPtr, this);
    }

    public void setAccount_id(int i) {
        VxClientProxyJNI.vx_buddy_t_account_id_set(this.swigCPtr, this, i);
    }

    public void setAccount_name(String str) {
        VxClientProxyJNI.vx_buddy_t_account_name_set(this.swigCPtr, this, str);
    }

    public void setBuddy_data(String str) {
        VxClientProxyJNI.vx_buddy_t_buddy_data_set(this.swigCPtr, this, str);
    }

    public void setBuddy_uri(String str) {
        VxClientProxyJNI.vx_buddy_t_buddy_uri_set(this.swigCPtr, this, str);
    }

    public void setDisplay_name(String str) {
        VxClientProxyJNI.vx_buddy_t_display_name_set(this.swigCPtr, this, str);
    }

    public void setParent_group_id(int i) {
        VxClientProxyJNI.vx_buddy_t_parent_group_id_set(this.swigCPtr, this, i);
    }
}
