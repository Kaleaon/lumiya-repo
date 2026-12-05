package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_aux_connectivity_info_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_aux_connectivity_info_t() {
        this(VxClientProxyJNI.new_vx_req_aux_connectivity_info_t(), true);
    }

    protected vx_req_aux_connectivity_info_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_aux_connectivity_info_t com_vivox_service_vx_req_aux_connectivity_info_t) {
        if (com_vivox_service_vx_req_aux_connectivity_info_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_aux_connectivity_info_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getAcct_mgmt_server() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_acct_mgmt_server_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_aux_connectivity_info_t_base_get = VxClientProxyJNI.vx_req_aux_connectivity_info_t_base_get(this.swigCPtr, this);
        if (vx_req_aux_connectivity_info_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_aux_connectivity_info_t_base_get, false);
    }

    public int getEcho_port() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_echo_port_get(this.swigCPtr, this);
    }

    public String getEcho_server() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_echo_server_get(this.swigCPtr, this);
    }

    public String getStun_server() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_stun_server_get(this.swigCPtr, this);
    }

    public int getTimeout() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_timeout_get(this.swigCPtr, this);
    }

    public String getWell_known_ip() {
        return VxClientProxyJNI.vx_req_aux_connectivity_info_t_well_known_ip_get(this.swigCPtr, this);
    }

    public void setAcct_mgmt_server(String str) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_acct_mgmt_server_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setEcho_port(int i) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_echo_port_set(this.swigCPtr, this, i);
    }

    public void setEcho_server(String str) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_echo_server_set(this.swigCPtr, this, str);
    }

    public void setStun_server(String str) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_stun_server_set(this.swigCPtr, this, str);
    }

    public void setTimeout(int i) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_timeout_set(this.swigCPtr, this, i);
    }

    public void setWell_known_ip(String str) {
        VxClientProxyJNI.vx_req_aux_connectivity_info_t_well_known_ip_set(this.swigCPtr, this, str);
    }
}
