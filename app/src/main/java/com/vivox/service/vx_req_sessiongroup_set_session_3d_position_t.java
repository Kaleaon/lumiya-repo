package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_sessiongroup_set_session_3d_position_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_sessiongroup_set_session_3d_position_t() {
        this(VxClientProxyJNI.new_vx_req_sessiongroup_set_session_3d_position_t(), true);
    }

    protected vx_req_sessiongroup_set_session_3d_position_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_sessiongroup_set_session_3d_position_t com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t) {
        if (com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_sessiongroup_set_session_3d_position_t.swigCPtr;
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
        long vx_req_sessiongroup_set_session_3d_position_t_base_get = VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_base_get(this.swigCPtr, this);
        if (vx_req_sessiongroup_set_session_3d_position_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_sessiongroup_set_session_3d_position_t_base_get, false);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_double getSpeaker_at_orientation() {
        long vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_get = VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_get(this.swigCPtr, this);
        if (vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_double(vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_get, false);
    }

    public SWIGTYPE_p_double getSpeaker_position() {
        long vx_req_sessiongroup_set_session_3d_position_t_speaker_position_get = VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_speaker_position_get(this.swigCPtr, this);
        if (vx_req_sessiongroup_set_session_3d_position_t_speaker_position_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_double(vx_req_sessiongroup_set_session_3d_position_t_speaker_position_get, false);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setSpeaker_at_orientation(SWIGTYPE_p_double sWIGTYPE_p_double) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_speaker_at_orientation_set(this.swigCPtr, this, SWIGTYPE_p_double.getCPtr(sWIGTYPE_p_double));
    }

    public void setSpeaker_position(SWIGTYPE_p_double sWIGTYPE_p_double) {
        VxClientProxyJNI.vx_req_sessiongroup_set_session_3d_position_t_speaker_position_set(this.swigCPtr, this, SWIGTYPE_p_double.getCPtr(sWIGTYPE_p_double));
    }
}
