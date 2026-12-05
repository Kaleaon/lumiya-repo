package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_sessiongroup_updated_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_sessiongroup_updated_t() {
        this(VxClientProxyJNI.new_vx_evt_sessiongroup_updated_t(), true);
    }

    protected vx_evt_sessiongroup_updated_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_sessiongroup_updated_t com_vivox_service_vx_evt_sessiongroup_updated_t) {
        if (com_vivox_service_vx_evt_sessiongroup_updated_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_sessiongroup_updated_t.swigCPtr;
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
        long vx_evt_sessiongroup_updated_t_base_get = VxClientProxyJNI.vx_evt_sessiongroup_updated_t_base_get(this.swigCPtr, this);
        if (vx_evt_sessiongroup_updated_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_sessiongroup_updated_t_base_get, false);
    }

    public vx_sessiongroup_playback_mode getCurrent_playback_mode() {
        return vx_sessiongroup_playback_mode.swigToEnum(VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_playback_mode_get(this.swigCPtr, this));
    }

    public double getCurrent_playback_speed() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_playback_speed_get(this.swigCPtr, this);
    }

    public String getCurrent_recording_filename() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_recording_filename_get(this.swigCPtr, this);
    }

    public long getFirst_frame_timestamp_us() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_first_frame_timestamp_us_get(this.swigCPtr, this);
    }

    public int getFirst_loop_frame() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_first_loop_frame_get(this.swigCPtr, this);
    }

    public int getIn_delayed_playback() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_in_delayed_playback_get(this.swigCPtr, this);
    }

    public int getLast_loop_frame_played() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_last_loop_frame_played_get(this.swigCPtr, this);
    }

    public int getLoop_buffer_capacity() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_loop_buffer_capacity_get(this.swigCPtr, this);
    }

    public int getPlayback_paused() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_playback_paused_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public int getTotal_loop_frames_captured() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_total_loop_frames_captured_get(this.swigCPtr, this);
    }

    public int getTotal_recorded_frames() {
        return VxClientProxyJNI.vx_evt_sessiongroup_updated_t_total_recorded_frames_get(this.swigCPtr, this);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setCurrent_playback_mode(vx_sessiongroup_playback_mode com_vivox_service_vx_sessiongroup_playback_mode) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_playback_mode_set(this.swigCPtr, this, com_vivox_service_vx_sessiongroup_playback_mode.swigValue());
    }

    public void setCurrent_playback_speed(double d) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_playback_speed_set(this.swigCPtr, this, d);
    }

    public void setCurrent_recording_filename(String str) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_current_recording_filename_set(this.swigCPtr, this, str);
    }

    public void setFirst_frame_timestamp_us(long j) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_first_frame_timestamp_us_set(this.swigCPtr, this, j);
    }

    public void setFirst_loop_frame(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_first_loop_frame_set(this.swigCPtr, this, i);
    }

    public void setIn_delayed_playback(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_in_delayed_playback_set(this.swigCPtr, this, i);
    }

    public void setLast_loop_frame_played(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_last_loop_frame_played_set(this.swigCPtr, this, i);
    }

    public void setLoop_buffer_capacity(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_loop_buffer_capacity_set(this.swigCPtr, this, i);
    }

    public void setPlayback_paused(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_playback_paused_set(this.swigCPtr, this, i);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setTotal_loop_frames_captured(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_total_loop_frames_captured_set(this.swigCPtr, this, i);
    }

    public void setTotal_recorded_frames(int i) {
        VxClientProxyJNI.vx_evt_sessiongroup_updated_t_total_recorded_frames_set(this.swigCPtr, this, i);
    }
}
