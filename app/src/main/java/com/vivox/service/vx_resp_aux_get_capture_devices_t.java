package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_aux_get_capture_devices_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_aux_get_capture_devices_t() {
        this(VxClientProxyJNI.new_vx_resp_aux_get_capture_devices_t(), true);
    }

    protected vx_resp_aux_get_capture_devices_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_aux_get_capture_devices_t com_vivox_service_vx_resp_aux_get_capture_devices_t) {
        if (com_vivox_service_vx_resp_aux_get_capture_devices_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_aux_get_capture_devices_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public vx_resp_base_t getBase() {
        long vx_resp_aux_get_capture_devices_t_base_get = VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_base_get(this.swigCPtr, this);
        if (vx_resp_aux_get_capture_devices_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_aux_get_capture_devices_t_base_get, false);
    }

    public SWIGTYPE_p_p_vx_device getCapture_devices() {
        long vx_resp_aux_get_capture_devices_t_capture_devices_get = VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_capture_devices_get(this.swigCPtr, this);
        if (vx_resp_aux_get_capture_devices_t_capture_devices_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_device(vx_resp_aux_get_capture_devices_t_capture_devices_get, false);
    }

    public int getCount() {
        return VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_count_get(this.swigCPtr, this);
    }

    public vx_device_t getCurrent_capture_device() {
        long vx_resp_aux_get_capture_devices_t_current_capture_device_get = VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_current_capture_device_get(this.swigCPtr, this);
        if (vx_resp_aux_get_capture_devices_t_current_capture_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_get_capture_devices_t_current_capture_device_get, false);
    }

    public vx_device_t getEffective_capture_device() {
        long vx_resp_aux_get_capture_devices_t_effective_capture_device_get = VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_effective_capture_device_get(this.swigCPtr, this);
        if (vx_resp_aux_get_capture_devices_t_effective_capture_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_get_capture_devices_t_effective_capture_device_get, false);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setCapture_devices(SWIGTYPE_p_p_vx_device sWIGTYPE_p_p_vx_device) {
        VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_capture_devices_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_device.getCPtr(sWIGTYPE_p_p_vx_device));
    }

    public void setCount(int i) {
        VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_count_set(this.swigCPtr, this, i);
    }

    public void setCurrent_capture_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_current_capture_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public void setEffective_capture_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_get_capture_devices_t_effective_capture_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }
}
