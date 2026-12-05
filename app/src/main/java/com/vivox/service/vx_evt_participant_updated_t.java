package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_participant_updated_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_participant_updated_t() {
        this(VxClientProxyJNI.new_vx_evt_participant_updated_t(), true);
    }

    protected vx_evt_participant_updated_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_participant_updated_t com_vivox_service_vx_evt_participant_updated_t) {
        if (com_vivox_service_vx_evt_participant_updated_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_participant_updated_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public int getActive_media() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_active_media_get(this.swigCPtr, this);
    }

    public String getAlias_username() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_alias_username_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_participant_updated_t_base_get = VxClientProxyJNI.vx_evt_participant_updated_t_base_get(this.swigCPtr, this);
        if (vx_evt_participant_updated_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_participant_updated_t_base_get, false);
    }

    public int getDiagnostic_state_count() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_diagnostic_state_count_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_vx_participant_diagnostic_state_t getDiagnostic_states() {
        long vx_evt_participant_updated_t_diagnostic_states_get = VxClientProxyJNI.vx_evt_participant_updated_t_diagnostic_states_get(this.swigCPtr, this);
        if (vx_evt_participant_updated_t_diagnostic_states_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_vx_participant_diagnostic_state_t(vx_evt_participant_updated_t_diagnostic_states_get, false);
    }

    public double getEnergy() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_energy_get(this.swigCPtr, this);
    }

    public int getIs_moderator_muted() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_is_moderator_muted_get(this.swigCPtr, this);
    }

    public int getIs_moderator_text_muted() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_is_moderator_text_muted_get(this.swigCPtr, this);
    }

    public int getIs_muted_for_me() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_is_muted_for_me_get(this.swigCPtr, this);
    }

    public int getIs_speaking() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_is_speaking_get(this.swigCPtr, this);
    }

    public int getIs_text_muted_for_me() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_is_text_muted_for_me_get(this.swigCPtr, this);
    }

    public String getParticipant_uri() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_participant_uri_get(this.swigCPtr, this);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public vx_participant_type getType() {
        return vx_participant_type.swigToEnum(VxClientProxyJNI.vx_evt_participant_updated_t_type_get(this.swigCPtr, this));
    }

    public int getVolume() {
        return VxClientProxyJNI.vx_evt_participant_updated_t_volume_get(this.swigCPtr, this);
    }

    public void setActive_media(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_active_media_set(this.swigCPtr, this, i);
    }

    public void setAlias_username(String str) {
        VxClientProxyJNI.vx_evt_participant_updated_t_alias_username_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_participant_updated_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setDiagnostic_state_count(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_diagnostic_state_count_set(this.swigCPtr, this, i);
    }

    public void setDiagnostic_states(SWIGTYPE_p_vx_participant_diagnostic_state_t sWIGTYPE_p_vx_participant_diagnostic_state_t) {
        VxClientProxyJNI.vx_evt_participant_updated_t_diagnostic_states_set(this.swigCPtr, this, SWIGTYPE_p_vx_participant_diagnostic_state_t.getCPtr(sWIGTYPE_p_vx_participant_diagnostic_state_t));
    }

    public void setEnergy(double d) {
        VxClientProxyJNI.vx_evt_participant_updated_t_energy_set(this.swigCPtr, this, d);
    }

    public void setIs_moderator_muted(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_is_moderator_muted_set(this.swigCPtr, this, i);
    }

    public void setIs_moderator_text_muted(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_is_moderator_text_muted_set(this.swigCPtr, this, i);
    }

    public void setIs_muted_for_me(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_is_muted_for_me_set(this.swigCPtr, this, i);
    }

    public void setIs_speaking(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_is_speaking_set(this.swigCPtr, this, i);
    }

    public void setIs_text_muted_for_me(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_is_text_muted_for_me_set(this.swigCPtr, this, i);
    }

    public void setParticipant_uri(String str) {
        VxClientProxyJNI.vx_evt_participant_updated_t_participant_uri_set(this.swigCPtr, this, str);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_evt_participant_updated_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_participant_updated_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setType(vx_participant_type com_vivox_service_vx_participant_type) {
        VxClientProxyJNI.vx_evt_participant_updated_t_type_set(this.swigCPtr, this, com_vivox_service_vx_participant_type.swigValue());
    }

    public void setVolume(int i) {
        VxClientProxyJNI.vx_evt_participant_updated_t_volume_set(this.swigCPtr, this, i);
    }
}
