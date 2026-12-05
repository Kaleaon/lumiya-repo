package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_buddy_search_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_buddy_search_t() {
        this(VxClientProxyJNI.new_vx_req_account_buddy_search_t(), true);
    }

    protected vx_req_account_buddy_search_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_buddy_search_t com_vivox_service_vx_req_account_buddy_search_t) {
        if (com_vivox_service_vx_req_account_buddy_search_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_buddy_search_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_buddy_search_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_buddy_search_t_base_get = VxClientProxyJNI.vx_req_account_buddy_search_t_base_get(this.swigCPtr, this);
        if (vx_req_account_buddy_search_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_buddy_search_t_base_get, false);
    }

    public int getBegins_with() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_begins_with_get(this.swigCPtr, this);
    }

    public String getBuddy_display_name() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_display_name_get(this.swigCPtr, this);
    }

    public String getBuddy_email() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_email_get(this.swigCPtr, this);
    }

    public String getBuddy_first_name() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_first_name_get(this.swigCPtr, this);
    }

    public String getBuddy_last_name() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_last_name_get(this.swigCPtr, this);
    }

    public String getBuddy_user_name() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_user_name_get(this.swigCPtr, this);
    }

    public int getPage_number() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_page_number_get(this.swigCPtr, this);
    }

    public int getPage_size() {
        return VxClientProxyJNI.vx_req_account_buddy_search_t_page_size_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setBegins_with(int i) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_begins_with_set(this.swigCPtr, this, i);
    }

    public void setBuddy_display_name(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_display_name_set(this.swigCPtr, this, str);
    }

    public void setBuddy_email(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_email_set(this.swigCPtr, this, str);
    }

    public void setBuddy_first_name(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_first_name_set(this.swigCPtr, this, str);
    }

    public void setBuddy_last_name(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_last_name_set(this.swigCPtr, this, str);
    }

    public void setBuddy_user_name(String str) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_buddy_user_name_set(this.swigCPtr, this, str);
    }

    public void setPage_number(int i) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_page_number_set(this.swigCPtr, this, i);
    }

    public void setPage_size(int i) {
        VxClientProxyJNI.vx_req_account_buddy_search_t_page_size_set(this.swigCPtr, this, i);
    }
}
