package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_media_completion_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_media_completion_t() {
        this(VxClientProxyJNI.new_vx_evt_media_completion_t(), true);
    }

    protected vx_evt_media_completion_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_media_completion_t com_vivox_service_vx_evt_media_completion_t) {
        if (com_vivox_service_vx_evt_media_completion_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_media_completion_t.swigCPtr;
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
        long vx_evt_media_completion_t_base_get = VxClientProxyJNI.vx_evt_media_completion_t_base_get(this.swigCPtr, this);
        if (vx_evt_media_completion_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_media_completion_t_base_get, false);
    }

    public vx_media_completion_type getCompletion_type() {
        return vx_media_completion_type.swigToEnum(VxClientProxyJNI.vx_evt_media_completion_t_completion_type_get(this.swigCPtr, this));
    }

    public String getSessiongroup_handle() {
        return VxClientProxyJNI.vx_evt_media_completion_t_sessiongroup_handle_get(this.swigCPtr, this);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_media_completion_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setCompletion_type(vx_media_completion_type com_vivox_service_vx_media_completion_type) {
        VxClientProxyJNI.vx_evt_media_completion_t_completion_type_set(this.swigCPtr, this, com_vivox_service_vx_media_completion_type.swigValue());
    }

    public void setSessiongroup_handle(String str) {
        VxClientProxyJNI.vx_evt_media_completion_t_sessiongroup_handle_set(this.swigCPtr, this, str);
    }
}
