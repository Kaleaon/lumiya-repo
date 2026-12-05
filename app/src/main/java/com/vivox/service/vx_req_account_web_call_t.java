package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_web_call_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_web_call_t() {
        this(VxClientProxyJNI.new_vx_req_account_web_call_t(), true);
    }

    protected vx_req_account_web_call_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_web_call_t com_vivox_service_vx_req_account_web_call_t) {
        if (com_vivox_service_vx_req_account_web_call_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_web_call_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_web_call_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_web_call_t_base_get = VxClientProxyJNI.vx_req_account_web_call_t_base_get(this.swigCPtr, this);
        if (vx_req_account_web_call_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_web_call_t_base_get, false);
    }

    public int getParameter_count() {
        return VxClientProxyJNI.vx_req_account_web_call_t_parameter_count_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_p_vx_name_value_pair getParameters() {
        long vx_req_account_web_call_t_parameters_get = VxClientProxyJNI.vx_req_account_web_call_t_parameters_get(this.swigCPtr, this);
        if (vx_req_account_web_call_t_parameters_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_name_value_pair(vx_req_account_web_call_t_parameters_get, false);
    }

    public String getRelative_path() {
        return VxClientProxyJNI.vx_req_account_web_call_t_relative_path_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_web_call_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_web_call_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setParameter_count(int i) {
        VxClientProxyJNI.vx_req_account_web_call_t_parameter_count_set(this.swigCPtr, this, i);
    }

    public void setParameters(SWIGTYPE_p_p_vx_name_value_pair sWIGTYPE_p_p_vx_name_value_pair) {
        VxClientProxyJNI.vx_req_account_web_call_t_parameters_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_name_value_pair.getCPtr(sWIGTYPE_p_p_vx_name_value_pair));
    }

    public void setRelative_path(String str) {
        VxClientProxyJNI.vx_req_account_web_call_t_relative_path_set(this.swigCPtr, this, str);
    }
}
