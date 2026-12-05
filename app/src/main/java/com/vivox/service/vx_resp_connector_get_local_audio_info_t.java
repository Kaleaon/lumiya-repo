package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_connector_get_local_audio_info_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_connector_get_local_audio_info_t() {
        this(VxClientProxyJNI.new_vx_resp_connector_get_local_audio_info_t(), true);
    }

    protected vx_resp_connector_get_local_audio_info_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_connector_get_local_audio_info_t com_vivox_service_vx_resp_connector_get_local_audio_info_t) {
        if (com_vivox_service_vx_resp_connector_get_local_audio_info_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_connector_get_local_audio_info_t.swigCPtr;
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
        long vx_resp_connector_get_local_audio_info_t_base_get = VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_base_get(this.swigCPtr, this);
        if (vx_resp_connector_get_local_audio_info_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_connector_get_local_audio_info_t_base_get, false);
    }

    public int getIs_mic_muted() {
        return VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_is_mic_muted_get(this.swigCPtr, this);
    }

    public int getIs_speaker_muted() {
        return VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_is_speaker_muted_get(this.swigCPtr, this);
    }

    public int getMic_volume() {
        return VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_mic_volume_get(this.swigCPtr, this);
    }

    public int getSpeaker_volume() {
        return VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_speaker_volume_get(this.swigCPtr, this);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setIs_mic_muted(int i) {
        VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_is_mic_muted_set(this.swigCPtr, this, i);
    }

    public void setIs_speaker_muted(int i) {
        VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_is_speaker_muted_set(this.swigCPtr, this, i);
    }

    public void setMic_volume(int i) {
        VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_mic_volume_set(this.swigCPtr, this, i);
    }

    public void setSpeaker_volume(int i) {
        VxClientProxyJNI.vx_resp_connector_get_local_audio_info_t_speaker_volume_set(this.swigCPtr, this, i);
    }
}
