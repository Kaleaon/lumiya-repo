package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_connector_set_local_speaker_volume_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_connector_set_local_speaker_volume_t() {
        this(VxClientProxyJNI.new_vx_req_connector_set_local_speaker_volume_t(), true);
    }

    protected vx_req_connector_set_local_speaker_volume_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_connector_set_local_speaker_volume_t com_vivox_service_vx_req_connector_set_local_speaker_volume_t) {
        if (com_vivox_service_vx_req_connector_set_local_speaker_volume_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_connector_set_local_speaker_volume_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_req_base_t getBase() {
        long vx_req_connector_set_local_speaker_volume_t_base_get = VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_base_get(this.swigCPtr, this);
        if (vx_req_connector_set_local_speaker_volume_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_connector_set_local_speaker_volume_t_base_get, false);
    }

    public String getConnector_handle() {
        return VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_connector_handle_get(this.swigCPtr, this);
    }

    public int getVolume() {
        return VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_volume_get(this.swigCPtr, this);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setConnector_handle(String str) {
        VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_connector_handle_set(this.swigCPtr, this, str);
    }

    public void setVolume(int i) {
        VxClientProxyJNI.vx_req_connector_set_local_speaker_volume_t_volume_set(this.swigCPtr, this, i);
    }
}
