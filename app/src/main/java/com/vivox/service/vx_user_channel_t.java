package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_user_channel_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_user_channel_t() {
        this(VxClientProxyJNI.new_vx_user_channel_t(), true);
    }

    protected vx_user_channel_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_user_channel_t com_vivox_service_vx_user_channel_t) {
        if (com_vivox_service_vx_user_channel_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_user_channel_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getName() {
        return VxClientProxyJNI.vx_user_channel_t_name_get(this.swigCPtr, this);
    }

    public String getUri() {
        return VxClientProxyJNI.vx_user_channel_t_uri_get(this.swigCPtr, this);
    }

    public void setName(String str) {
        VxClientProxyJNI.vx_user_channel_t_name_set(this.swigCPtr, this, str);
    }

    public void setUri(String str) {
        VxClientProxyJNI.vx_user_channel_t_uri_set(this.swigCPtr, this, str);
    }
}
