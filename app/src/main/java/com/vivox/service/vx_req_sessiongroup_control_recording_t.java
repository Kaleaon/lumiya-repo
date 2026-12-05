package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_sessiongroup_control_recording_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_sessiongroup_control_recording_t() {
        this(VxClientProxyJNI.new_vx_req_sessiongroup_control_recording_t(), true);
    }

    protected vx_req_sessiongroup_control_recording_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_sessiongroup_control_recording_t com_vivox_service_vx_req_sessiongroup_control_recording_t) {
        if (com_vivox_service_vx_req_sessiongroup_control_recording_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_sessiongroup_control_recording_t.swigCPtr;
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
        long vx_req_sessiongroup_control_recording_t_base_get = VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_base_get(this.swigCPtr, this);
        if (vx_req_sessiongroup_control_recording_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_sessiongroup_control_recording_t_base_get, false);
    }

    public int getDelta_frames_per_control_frame() {
        return VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_delta_frames_per_control_frame_get(this.swigCPtr, this);
    }

    public int getEnable_audio_recording_events() {
        return VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_enable_audio_recording_events_get(this.swigCPtr, this);
    }

    public String getFilename() {
        return VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_filename_get(this.swigCPtr, this);
    }

    public int getLoop_mode_duration_seconds() {
        return VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_loop_mode_duration_seconds_get(this.swigCPtr, this);
    }

    public vx_sessiongroup_recording_control_type getRecording_control_type() {
        return vx_sessiongroup_recording_control_type.swigToEnum(VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_recording_control_type_get(this.swigCPtr, this));
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setDelta_frames_per_control_frame(int i) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_delta_frames_per_control_frame_set(this.swigCPtr, this, i);
    }

    public void setEnable_audio_recording_events(int i) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_enable_audio_recording_events_set(this.swigCPtr, this, i);
    }

    public void setFilename(String str) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_filename_set(this.swigCPtr, this, str);
    }

    public void setLoop_mode_duration_seconds(int i) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_loop_mode_duration_seconds_set(this.swigCPtr, this, i);
    }

    public void setRecording_control_type(vx_sessiongroup_recording_control_type com_vivox_service_vx_sessiongroup_recording_control_type) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_recording_control_type_set(this.swigCPtr, this, com_vivox_service_vx_sessiongroup_recording_control_type.swigValue());
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_req_sessiongroup_control_recording_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }
}
