package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_recording_frame_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_recording_frame_t() {
        this(VxClientProxyJNI.new_vx_recording_frame_t(), true);
    }

    protected vx_recording_frame_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_recording_frame_t com_vivox_service_vx_recording_frame_t) {
        if (com_vivox_service_vx_recording_frame_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_recording_frame_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr != 0 && this.swigCMemOwn) {
            this.swigCMemOwn = false;
            VxClientProxyJNI.delete_vx_recording_frame_t(this.swigCPtr);
        }
        this.swigCPtr = 0L;
    }

    protected void finalize() {
        delete();
    }

    public SWIGTYPE_p_void getFrame_data() {
        long vx_recording_frame_t_frame_data_get = VxClientProxyJNI.vx_recording_frame_t_frame_data_get(this.swigCPtr, this);
        if (vx_recording_frame_t_frame_data_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_void(vx_recording_frame_t_frame_data_get, false);
    }

    public int getFrame_size() {
        return VxClientProxyJNI.vx_recording_frame_t_frame_size_get(this.swigCPtr, this);
    }

    public vx_recording_frame_type_t getFrame_type() {
        return vx_recording_frame_type_t.swigToEnum(VxClientProxyJNI.vx_recording_frame_t_frame_type_get(this.swigCPtr, this));
    }

    public void setFrame_data(SWIGTYPE_p_void sWIGTYPE_p_void) {
        VxClientProxyJNI.vx_recording_frame_t_frame_data_set(this.swigCPtr, this, SWIGTYPE_p_void.getCPtr(sWIGTYPE_p_void));
    }

    public void setFrame_size(int i) {
        VxClientProxyJNI.vx_recording_frame_t_frame_size_set(this.swigCPtr, this, i);
    }

    public void setFrame_type(vx_recording_frame_type_t com_vivox_service_vx_recording_frame_type_t) {
        VxClientProxyJNI.vx_recording_frame_t_frame_type_set(this.swigCPtr, this, com_vivox_service_vx_recording_frame_type_t.swigValue());
    }
}
