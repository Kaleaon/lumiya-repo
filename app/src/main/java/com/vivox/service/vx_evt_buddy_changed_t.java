package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_buddy_changed_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_buddy_changed_t() {
        this(VxClientProxyJNI.new_vx_evt_buddy_changed_t(), true);
    }

    protected vx_evt_buddy_changed_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_buddy_changed_t com_vivox_service_vx_evt_buddy_changed_t) {
        if (com_vivox_service_vx_evt_buddy_changed_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_buddy_changed_t.swigCPtr;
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
        return VxClientProxyJNI.vx_evt_buddy_changed_t_account_handle_get(this.swigCPtr, this);
    }

    public int getAccount_id() {
        return VxClientProxyJNI.vx_evt_buddy_changed_t_account_id_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_buddy_changed_t_base_get = VxClientProxyJNI.vx_evt_buddy_changed_t_base_get(this.swigCPtr, this);
        if (vx_evt_buddy_changed_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_buddy_changed_t_base_get, false);
    }

    public String getBuddy_data() {
        return VxClientProxyJNI.vx_evt_buddy_changed_t_buddy_data_get(this.swigCPtr, this);
    }

    public String getBuddy_uri() {
        return VxClientProxyJNI.vx_evt_buddy_changed_t_buddy_uri_get(this.swigCPtr, this);
    }

    public vx_change_type_t getChange_type() {
        return vx_change_type_t.swigToEnum(VxClientProxyJNI.vx_evt_buddy_changed_t_change_type_get(this.swigCPtr, this));
    }

    public String getDisplay_name() {
        return VxClientProxyJNI.vx_evt_buddy_changed_t_display_name_get(this.swigCPtr, this);
    }

    public int getGroup_id() {
        return VxClientProxyJNI.vx_evt_buddy_changed_t_group_id_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setAccount_id(int i) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_account_id_set(this.swigCPtr, this, i);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setBuddy_data(String str) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_buddy_data_set(this.swigCPtr, this, str);
    }

    public void setBuddy_uri(String str) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_buddy_uri_set(this.swigCPtr, this, str);
    }

    public void setChange_type(vx_change_type_t com_vivox_service_vx_change_type_t) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_change_type_set(this.swigCPtr, this, com_vivox_service_vx_change_type_t.swigValue());
    }

    public void setDisplay_name(String str) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_display_name_set(this.swigCPtr, this, str);
    }

    public void setGroup_id(int i) {
        VxClientProxyJNI.vx_evt_buddy_changed_t_group_id_set(this.swigCPtr, this, i);
    }
}
