package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_aux_audio_properties_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_aux_audio_properties_t() {
        this(VxClientProxyJNI.new_vx_evt_aux_audio_properties_t(), true);
    }

    protected vx_evt_aux_audio_properties_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_aux_audio_properties_t com_vivox_service_vx_evt_aux_audio_properties_t) {
        if (com_vivox_service_vx_evt_aux_audio_properties_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_aux_audio_properties_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_evt_base_t getBase() {
        long vx_evt_aux_audio_properties_t_base_get = VxClientProxyJNI.vx_evt_aux_audio_properties_t_base_get(this.swigCPtr, this);
        if (vx_evt_aux_audio_properties_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_aux_audio_properties_t_base_get, false);
    }

    public double getMic_energy() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_energy_get(this.swigCPtr, this);
    }

    public int getMic_is_active() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_is_active_get(this.swigCPtr, this);
    }

    public int getMic_volume() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_volume_get(this.swigCPtr, this);
    }

    public double getSpeaker_energy() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_energy_get(this.swigCPtr, this);
    }

    public int getSpeaker_is_active() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_is_active_get(this.swigCPtr, this);
    }

    public int getSpeaker_volume() {
        return VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_volume_get(this.swigCPtr, this);
    }

    public vx_aux_audio_properties_state getState() {
        return vx_aux_audio_properties_state.swigToEnum(VxClientProxyJNI.vx_evt_aux_audio_properties_t_state_get(this.swigCPtr, this));
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setMic_energy(double d) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_energy_set(this.swigCPtr, this, d);
    }

    public void setMic_is_active(int i) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_is_active_set(this.swigCPtr, this, i);
    }

    public void setMic_volume(int i) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_mic_volume_set(this.swigCPtr, this, i);
    }

    public void setSpeaker_energy(double d) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_energy_set(this.swigCPtr, this, d);
    }

    public void setSpeaker_is_active(int i) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_is_active_set(this.swigCPtr, this, i);
    }

    public void setSpeaker_volume(int i) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_speaker_volume_set(this.swigCPtr, this, i);
    }

    public void setState(vx_aux_audio_properties_state com_vivox_service_vx_aux_audio_properties_state) {
        VxClientProxyJNI.vx_evt_aux_audio_properties_t_state_set(this.swigCPtr, this, com_vivox_service_vx_aux_audio_properties_state.swigValue());
    }
}
