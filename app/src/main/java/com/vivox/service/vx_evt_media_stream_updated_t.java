package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_media_stream_updated_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_media_stream_updated_t() {
        this(VxClientProxyJNI.new_vx_evt_media_stream_updated_t(), true);
    }

    protected vx_evt_media_stream_updated_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_media_stream_updated_t com_vivox_service_vx_evt_media_stream_updated_t) {
        if (com_vivox_service_vx_evt_media_stream_updated_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_media_stream_updated_t.swigCPtr;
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
        long vx_evt_media_stream_updated_t_base_get = VxClientProxyJNI.vx_evt_media_stream_updated_t_base_get(this.swigCPtr, this);
        if (vx_evt_media_stream_updated_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_media_stream_updated_t_base_get, false);
    }

    public String getDurable_media_id() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_durable_media_id_get(this.swigCPtr, this);
    }

    public int getIncoming() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_incoming_get(this.swigCPtr, this);
    }

    public String getMedia_probe_server() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_media_probe_server_get(this.swigCPtr, this);
    }

    public String getSession_handle() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_session_handle_get(this.swigCPtr, this);
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public vx_session_media_state getState() {
        return vx_session_media_state.swigToEnum(VxClientProxyJNI.vx_evt_media_stream_updated_t_state_get(this.swigCPtr, this));
    }

    public int getStatus_code() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_status_code_get(this.swigCPtr, this);
    }

    public String getStatus_string() {
        return VxClientProxyJNI.vx_evt_media_stream_updated_t_status_string_get(this.swigCPtr, this);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setDurable_media_id(String str) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_durable_media_id_set(this.swigCPtr, this, str);
    }

    public void setIncoming(int i) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_incoming_set(this.swigCPtr, this, i);
    }

    public void setMedia_probe_server(String str) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_media_probe_server_set(this.swigCPtr, this, str);
    }

    public void setSession_handle(String str) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_session_handle_set(this.swigCPtr, this, str);
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }

    public void setState(vx_session_media_state com_vivox_service_vx_session_media_state) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_state_set(this.swigCPtr, this, com_vivox_service_vx_session_media_state.swigValue());
    }

    public void setStatus_code(int i) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_status_code_set(this.swigCPtr, this, i);
    }

    public void setStatus_string(String str) {
        VxClientProxyJNI.vx_evt_media_stream_updated_t_status_string_set(this.swigCPtr, this, str);
    }
}
