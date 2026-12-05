package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_account_list_buddies_and_groups_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_account_list_buddies_and_groups_t() {
        this(VxClientProxyJNI.new_vx_resp_account_list_buddies_and_groups_t(), true);
    }

    protected vx_resp_account_list_buddies_and_groups_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_account_list_buddies_and_groups_t com_vivox_service_vx_resp_account_list_buddies_and_groups_t) {
        if (com_vivox_service_vx_resp_account_list_buddies_and_groups_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_account_list_buddies_and_groups_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_resp_base_t getBase() {
        long vx_resp_account_list_buddies_and_groups_t_base_get = VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_base_get(this.swigCPtr, this);
        if (vx_resp_account_list_buddies_and_groups_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_account_list_buddies_and_groups_t_base_get, false);
    }

    public SWIGTYPE_p_p_vx_buddy getBuddies() {
        long vx_resp_account_list_buddies_and_groups_t_buddies_get = VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_buddies_get(this.swigCPtr, this);
        if (vx_resp_account_list_buddies_and_groups_t_buddies_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_buddy(vx_resp_account_list_buddies_and_groups_t_buddies_get, false);
    }

    public int getBuddy_count() {
        return VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_buddy_count_get(this.swigCPtr, this);
    }

    public int getGroup_count() {
        return VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_group_count_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_p_vx_group getGroups() {
        long vx_resp_account_list_buddies_and_groups_t_groups_get = VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_groups_get(this.swigCPtr, this);
        if (vx_resp_account_list_buddies_and_groups_t_groups_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_group(vx_resp_account_list_buddies_and_groups_t_groups_get, false);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setBuddies(SWIGTYPE_p_p_vx_buddy sWIGTYPE_p_p_vx_buddy) {
        VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_buddies_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_buddy.getCPtr(sWIGTYPE_p_p_vx_buddy));
    }

    public void setBuddy_count(int i) {
        VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_buddy_count_set(this.swigCPtr, this, i);
    }

    public void setGroup_count(int i) {
        VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_group_count_set(this.swigCPtr, this, i);
    }

    public void setGroups(SWIGTYPE_p_p_vx_group sWIGTYPE_p_p_vx_group) {
        VxClientProxyJNI.vx_resp_account_list_buddies_and_groups_t_groups_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_group.getCPtr(sWIGTYPE_p_p_vx_group));
    }
}
