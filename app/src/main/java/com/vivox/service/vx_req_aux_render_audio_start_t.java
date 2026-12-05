package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_aux_render_audio_start_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_aux_render_audio_start_t() {
        this(VxClientProxyJNI.new_vx_req_aux_render_audio_start_t(), true);
    }

    protected vx_req_aux_render_audio_start_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_aux_render_audio_start_t com_vivox_service_vx_req_aux_render_audio_start_t) {
        if (com_vivox_service_vx_req_aux_render_audio_start_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_aux_render_audio_start_t.swigCPtr;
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
        long vx_req_aux_render_audio_start_t_base_get = VxClientProxyJNI.vx_req_aux_render_audio_start_t_base_get(this.swigCPtr, this);
        if (vx_req_aux_render_audio_start_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_aux_render_audio_start_t_base_get, false);
    }

    public int getLoop() {
        return VxClientProxyJNI.vx_req_aux_render_audio_start_t_loop_get(this.swigCPtr, this);
    }

    public String getPath() {
        return VxClientProxyJNI.vx_req_aux_render_audio_start_t_path_get(this.swigCPtr, this);
    }

    public String getSound_file_path() {
        return VxClientProxyJNI.vx_req_aux_render_audio_start_t_sound_file_path_get(this.swigCPtr, this);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_aux_render_audio_start_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setLoop(int i) {
        VxClientProxyJNI.vx_req_aux_render_audio_start_t_loop_set(this.swigCPtr, this, i);
    }

    public void setPath(String str) {
        VxClientProxyJNI.vx_req_aux_render_audio_start_t_path_set(this.swigCPtr, this, str);
    }

    public void setSound_file_path(String str) {
        VxClientProxyJNI.vx_req_aux_render_audio_start_t_sound_file_path_set(this.swigCPtr, this, str);
    }
}
