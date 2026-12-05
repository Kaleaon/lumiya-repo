package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_aux_connectivity_info_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_aux_connectivity_info_t() {
        this(VxClientProxyJNI.new_vx_resp_aux_connectivity_info_t(), true);
    }

    protected vx_resp_aux_connectivity_info_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_aux_connectivity_info_t com_vivox_service_vx_resp_aux_connectivity_info_t) {
        if (com_vivox_service_vx_resp_aux_connectivity_info_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_aux_connectivity_info_t.swigCPtr;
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
        long vx_resp_aux_connectivity_info_t_base_get = VxClientProxyJNI.vx_resp_aux_connectivity_info_t_base_get(this.swigCPtr, this);
        if (vx_resp_aux_connectivity_info_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_aux_connectivity_info_t_base_get, false);
    }

    public int getCount() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_count_get(this.swigCPtr, this);
    }

    public int getEcho_port() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_echo_port_get(this.swigCPtr, this);
    }

    public String getEcho_server() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_echo_server_get(this.swigCPtr, this);
    }

    public int getFirst_sip_port() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_first_sip_port_get(this.swigCPtr, this);
    }

    public int getRtcp_port() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_rtcp_port_get(this.swigCPtr, this);
    }

    public int getRtp_port() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_rtp_port_get(this.swigCPtr, this);
    }

    public int getSecond_sip_port() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_second_sip_port_get(this.swigCPtr, this);
    }

    public String getStun_server() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_stun_server_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_p_vx_connectivity_test_result getTest_results() {
        long vx_resp_aux_connectivity_info_t_test_results_get = VxClientProxyJNI.vx_resp_aux_connectivity_info_t_test_results_get(this.swigCPtr, this);
        if (vx_resp_aux_connectivity_info_t_test_results_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_connectivity_test_result(vx_resp_aux_connectivity_info_t_test_results_get, false);
    }

    public int getTimeout() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_timeout_get(this.swigCPtr, this);
    }

    public String getWell_known_ip() {
        return VxClientProxyJNI.vx_resp_aux_connectivity_info_t_well_known_ip_get(this.swigCPtr, this);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setCount(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_count_set(this.swigCPtr, this, i);
    }

    public void setEcho_port(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_echo_port_set(this.swigCPtr, this, i);
    }

    public void setEcho_server(String str) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_echo_server_set(this.swigCPtr, this, str);
    }

    public void setFirst_sip_port(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_first_sip_port_set(this.swigCPtr, this, i);
    }

    public void setRtcp_port(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_rtcp_port_set(this.swigCPtr, this, i);
    }

    public void setRtp_port(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_rtp_port_set(this.swigCPtr, this, i);
    }

    public void setSecond_sip_port(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_second_sip_port_set(this.swigCPtr, this, i);
    }

    public void setStun_server(String str) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_stun_server_set(this.swigCPtr, this, str);
    }

    public void setTest_results(SWIGTYPE_p_p_vx_connectivity_test_result sWIGTYPE_p_p_vx_connectivity_test_result) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_test_results_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_connectivity_test_result.getCPtr(sWIGTYPE_p_p_vx_connectivity_test_result));
    }

    public void setTimeout(int i) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_timeout_set(this.swigCPtr, this, i);
    }

    public void setWell_known_ip(String str) {
        VxClientProxyJNI.vx_resp_aux_connectivity_info_t_well_known_ip_set(this.swigCPtr, this, str);
    }
}
