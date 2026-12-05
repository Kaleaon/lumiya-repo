package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_aux_diagnostic_state_dump_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_aux_diagnostic_state_dump_t() {
        this(VxClientProxyJNI.new_vx_resp_aux_diagnostic_state_dump_t(), true);
    }

    protected vx_resp_aux_diagnostic_state_dump_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_aux_diagnostic_state_dump_t com_vivox_service_vx_resp_aux_diagnostic_state_dump_t) {
        if (com_vivox_service_vx_resp_aux_diagnostic_state_dump_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_aux_diagnostic_state_dump_t.swigCPtr;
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
        long vx_resp_aux_diagnostic_state_dump_t_base_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_base_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_aux_diagnostic_state_dump_t_base_get, false);
    }

    public vx_device_t getCurrent_capture_device() {
        long vx_resp_aux_diagnostic_state_dump_t_current_capture_device_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_current_capture_device_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_current_capture_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_diagnostic_state_dump_t_current_capture_device_get, false);
    }

    public vx_device_t getCurrent_render_device() {
        long vx_resp_aux_diagnostic_state_dump_t_current_render_device_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_current_render_device_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_current_render_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_diagnostic_state_dump_t_current_render_device_get, false);
    }

    public vx_device_t getEffective_capture_device() {
        long vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_get, false);
    }

    public vx_device_t getEffective_render_device() {
        long vx_resp_aux_diagnostic_state_dump_t_effective_render_device_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_effective_render_device_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_effective_render_device_get == 0) {
            return null;
        }
        return new vx_device_t(vx_resp_aux_diagnostic_state_dump_t_effective_render_device_get, false);
    }

    public int getState_connector_count() {
        return VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_state_connector_count_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_p_vx_state_connector getState_connectors() {
        long vx_resp_aux_diagnostic_state_dump_t_state_connectors_get = VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_state_connectors_get(this.swigCPtr, this);
        if (vx_resp_aux_diagnostic_state_dump_t_state_connectors_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_state_connector(vx_resp_aux_diagnostic_state_dump_t_state_connectors_get, false);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setCurrent_capture_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_current_capture_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public void setCurrent_render_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_current_render_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public void setEffective_capture_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_effective_capture_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public void setEffective_render_device(vx_device_t com_vivox_service_vx_device_t) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_effective_render_device_set(this.swigCPtr, this, vx_device_t.getCPtr(com_vivox_service_vx_device_t), com_vivox_service_vx_device_t);
    }

    public void setState_connector_count(int i) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_state_connector_count_set(this.swigCPtr, this, i);
    }

    public void setState_connectors(SWIGTYPE_p_p_vx_state_connector sWIGTYPE_p_p_vx_state_connector) {
        VxClientProxyJNI.vx_resp_aux_diagnostic_state_dump_t_state_connectors_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_state_connector.getCPtr(sWIGTYPE_p_p_vx_state_connector));
    }
}
