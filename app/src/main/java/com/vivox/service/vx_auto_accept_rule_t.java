package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_auto_accept_rule_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_auto_accept_rule_t() {
        this(VxClientProxyJNI.new_vx_auto_accept_rule_t(), true);
    }

    protected vx_auto_accept_rule_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_auto_accept_rule_t com_vivox_service_vx_auto_accept_rule_t) {
        if (com_vivox_service_vx_auto_accept_rule_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_auto_accept_rule_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0 && this.swigCMemOwn) {
            this.swigCMemOwn = false;
            VxClientProxyJNI.delete_vx_auto_accept_rule_t(this.swigCPtr);
        }
        this.swigCPtr = 0L;
    }

    protected void finalize() {
        delete();
    }

    public String getAuto_accept_mask() {
        return VxClientProxyJNI.vx_auto_accept_rule_t_auto_accept_mask_get(this.swigCPtr, this);
    }

    public String getAuto_accept_nickname() {
        return VxClientProxyJNI.vx_auto_accept_rule_t_auto_accept_nickname_get(this.swigCPtr, this);
    }

    public int getAuto_add_as_buddy() {
        return VxClientProxyJNI.vx_auto_accept_rule_t_auto_add_as_buddy_get(this.swigCPtr, this);
    }

    public void setAuto_accept_mask(String str) {
        VxClientProxyJNI.vx_auto_accept_rule_t_auto_accept_mask_set(this.swigCPtr, this, str);
    }

    public void setAuto_accept_nickname(String str) {
        VxClientProxyJNI.vx_auto_accept_rule_t_auto_accept_nickname_set(this.swigCPtr, this, str);
    }

    public void setAuto_add_as_buddy(int i) {
        VxClientProxyJNI.vx_auto_accept_rule_t_auto_add_as_buddy_set(this.swigCPtr, this, i);
    }
}
