package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_base_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_base_t() {
        this(VxClientProxyJNI.new_vx_evt_base_t(), true);
    }

    public vx_evt_base_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        if (com_vivox_service_vx_evt_base_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_base_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getExtended_status_info() {
        return VxClientProxyJNI.vx_evt_base_t_extended_status_info_get(this.swigCPtr, this);
    }

    public vx_message_base_t getMessage() {
        long vx_evt_base_t_message_get = VxClientProxyJNI.vx_evt_base_t_message_get(this.swigCPtr, this);
        if (vx_evt_base_t_message_get == 0) {
            return null;
        }
        return new vx_message_base_t(vx_evt_base_t_message_get, false);
    }

    public vx_event_type getType() {
        return vx_event_type.swigToEnum(VxClientProxyJNI.vx_evt_base_t_type_get(this.swigCPtr, this));
    }

    public void setExtended_status_info(String str) {
        VxClientProxyJNI.vx_evt_base_t_extended_status_info_set(this.swigCPtr, this, str);
    }

    public void setMessage(vx_message_base_t com_vivox_service_vx_message_base_t) {
        VxClientProxyJNI.vx_evt_base_t_message_set(this.swigCPtr, this, vx_message_base_t.getCPtr(com_vivox_service_vx_message_base_t), com_vivox_service_vx_message_base_t);
    }

    public void setType(vx_event_type com_vivox_service_vx_event_type) {
        VxClientProxyJNI.vx_evt_base_t_type_set(this.swigCPtr, this, com_vivox_service_vx_event_type.swigValue());
    }
}
