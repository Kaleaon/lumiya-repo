package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_account_list_auto_accept_rules_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_account_list_auto_accept_rules_t() {
        this(VxClientProxyJNI.new_vx_resp_account_list_auto_accept_rules_t(), true);
    }

    protected vx_resp_account_list_auto_accept_rules_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_account_list_auto_accept_rules_t com_vivox_service_vx_resp_account_list_auto_accept_rules_t) {
        if (com_vivox_service_vx_resp_account_list_auto_accept_rules_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_account_list_auto_accept_rules_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public SWIGTYPE_p_p_vx_auto_accept_rule getAuto_accept_rules() {
        long vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_get = VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_get(this.swigCPtr, this);
        if (vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_auto_accept_rule(vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_get, false);
    }

    public vx_resp_base_t getBase() {
        long vx_resp_account_list_auto_accept_rules_t_base_get = VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_base_get(this.swigCPtr, this);
        if (vx_resp_account_list_auto_accept_rules_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_account_list_auto_accept_rules_t_base_get, false);
    }

    public int getRule_count() {
        return VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_rule_count_get(this.swigCPtr, this);
    }

    public void setAuto_accept_rules(SWIGTYPE_p_p_vx_auto_accept_rule sWIGTYPE_p_p_vx_auto_accept_rule) {
        VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_auto_accept_rules_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_auto_accept_rule.getCPtr(sWIGTYPE_p_p_vx_auto_accept_rule));
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setRule_count(int i) {
        VxClientProxyJNI.vx_resp_account_list_auto_accept_rules_t_rule_count_set(this.swigCPtr, this, i);
    }
}
