package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_sessiongroup_control_audio_injection_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_sessiongroup_control_audio_injection_t() {
        this(VxClientProxyJNI.new_vx_resp_sessiongroup_control_audio_injection_t(), true);
    }

    protected vx_resp_sessiongroup_control_audio_injection_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_sessiongroup_control_audio_injection_t com_vivox_service_vx_resp_sessiongroup_control_audio_injection_t) {
        if (com_vivox_service_vx_resp_sessiongroup_control_audio_injection_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_sessiongroup_control_audio_injection_t.swigCPtr;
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
        long vx_resp_sessiongroup_control_audio_injection_t_base_get = VxClientProxyJNI.vx_resp_sessiongroup_control_audio_injection_t_base_get(this.swigCPtr, this);
        if (vx_resp_sessiongroup_control_audio_injection_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_sessiongroup_control_audio_injection_t_base_get, false);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_sessiongroup_control_audio_injection_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }
}
