package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_session_updated_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_session_updated_t() {
        this(VxClientProxyJNI.new_vx_evt_session_updated_t(), true);
    }

    protected vx_evt_session_updated_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_session_updated_t com_vivox_service_vx_evt_session_updated_t) {
        if (com_vivox_service_vx_evt_session_updated_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_session_updated_t.swigCPtr;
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
        long vx_evt_session_updated_t_base_get = VxClientProxyJNI.vx_evt_session_updated_t_base_get(this.swigCPtr, this);
        if (vx_evt_session_updated_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_session_updated_t_base_get, false);
    }

    public int getIs_ad_playing() {
        return VxClientProxyJNI.vx_evt_session_updated_t_is_ad_playing_get(this.swigCPtr, this);
    }

    public int getIs_focused() {
        return VxClientProxyJNI.vx_evt_session_updated_t_is_focused_get(this.swigCPtr, this);
    }

    public int getIs_muted() {
        return VxClientProxyJNI.vx_evt_session_updated_t_is_muted_get(this.swigCPtr, this);
    }

    public int getIs_text_muted() {
        return VxClientProxyJNI.vx_evt_session_updated_t_is_text_muted_get(this.swigCPtr, this);
    }

    public int getSession_font_id() {
        return VxClientProxyJNI.vx_evt_session_updated_t_session_font_id_get(this.swigCPtr, this);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_evt_session_updated_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_session_updated_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_double getSpeaker_position() {
        long vx_evt_session_updated_t_speaker_position_get = VxClientProxyJNI.vx_evt_session_updated_t_speaker_position_get(this.swigCPtr, this);
        if (vx_evt_session_updated_t_speaker_position_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_double(vx_evt_session_updated_t_speaker_position_get, false);
    }

    public int getTransmit_enabled() {
        return VxClientProxyJNI.vx_evt_session_updated_t_transmit_enabled_get(this.swigCPtr, this);
    }

    public String getUri() {
        return VxClientProxyJNI.vx_evt_session_updated_t_uri_get(this.swigCPtr, this);
    }

    public int getVolume() {
        return VxClientProxyJNI.vx_evt_session_updated_t_volume_get(this.swigCPtr, this);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_session_updated_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setIs_ad_playing(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_is_ad_playing_set(this.swigCPtr, this, i);
    }

    public void setIs_focused(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_is_focused_set(this.swigCPtr, this, i);
    }

    public void setIs_muted(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_is_muted_set(this.swigCPtr, this, i);
    }

    public void setIs_text_muted(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_is_text_muted_set(this.swigCPtr, this, i);
    }

    public void setSession_font_id(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_session_font_id_set(this.swigCPtr, this, i);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_evt_session_updated_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_session_updated_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setSpeaker_position(SWIGTYPE_p_double sWIGTYPE_p_double) {
        VxClientProxyJNI.vx_evt_session_updated_t_speaker_position_set(this.swigCPtr, this, SWIGTYPE_p_double.getCPtr(sWIGTYPE_p_double));
    }

    public void setTransmit_enabled(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_transmit_enabled_set(this.swigCPtr, this, i);
    }

    public void setUri(String str) {
        VxClientProxyJNI.vx_evt_session_updated_t_uri_set(this.swigCPtr, this, str);
    }

    public void setVolume(int i) {
        VxClientProxyJNI.vx_evt_session_updated_t_volume_set(this.swigCPtr, this, i);
    }
}
