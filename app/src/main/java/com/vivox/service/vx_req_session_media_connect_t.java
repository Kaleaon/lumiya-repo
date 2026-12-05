package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_session_media_connect_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_session_media_connect_t() {
        this(VxClientProxyJNI.new_vx_req_session_media_connect_t(), true);
    }

    protected vx_req_session_media_connect_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_session_media_connect_t com_vivox_service_vx_req_session_media_connect_t) {
        if (com_vivox_service_vx_req_session_media_connect_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_session_media_connect_t.swigCPtr;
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
        long vx_req_session_media_connect_t_base_get = VxClientProxyJNI.vx_req_session_media_connect_t_base_get(this.swigCPtr, this);
        if (vx_req_session_media_connect_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_session_media_connect_t_base_get, false);
    }

    public String getCapture_device_id() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_capture_device_id_get(this.swigCPtr, this);
    }

    public int getJitter_compensation() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_jitter_compensation_get(this.swigCPtr, this);
    }

    public int getLoop_mode_duration_seconds() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_loop_mode_duration_seconds_get(this.swigCPtr, this);
    }

    public vx_media_type getMedia() {
        return vx_media_type.swigToEnum(VxClientProxyJNI.vx_req_session_media_connect_t_media_get(this.swigCPtr, this));
    }

    public String getRender_device_id() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_render_device_id_get(this.swigCPtr, this);
    }

    public int getSession_font_id() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_session_font_id_get(this.swigCPtr, this);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_req_session_media_connect_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_session_media_connect_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setCapture_device_id(String str) {
        VxClientProxyJNI.vx_req_session_media_connect_t_capture_device_id_set(this.swigCPtr, this, str);
    }

    public void setJitter_compensation(int i) {
        VxClientProxyJNI.vx_req_session_media_connect_t_jitter_compensation_set(this.swigCPtr, this, i);
    }

    public void setLoop_mode_duration_seconds(int i) {
        VxClientProxyJNI.vx_req_session_media_connect_t_loop_mode_duration_seconds_set(this.swigCPtr, this, i);
    }

    public void setMedia(vx_media_type com_vivox_service_vx_media_type) {
        VxClientProxyJNI.vx_req_session_media_connect_t_media_set(this.swigCPtr, this, com_vivox_service_vx_media_type.swigValue());
    }

    public void setRender_device_id(String str) {
        VxClientProxyJNI.vx_req_session_media_connect_t_render_device_id_set(this.swigCPtr, this, str);
    }

    public void setSession_font_id(int i) {
        VxClientProxyJNI.vx_req_session_media_connect_t_session_font_id_set(this.swigCPtr, this, i);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_req_session_media_connect_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_req_session_media_connect_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }
}
