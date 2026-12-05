package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_channel_favorite_set_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_channel_favorite_set_t() {
        this(VxClientProxyJNI.new_vx_req_account_channel_favorite_set_t(), true);
    }

    protected vx_req_account_channel_favorite_set_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_channel_favorite_set_t com_vivox_service_vx_req_account_channel_favorite_set_t) {
        if (com_vivox_service_vx_req_account_channel_favorite_set_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_channel_favorite_set_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getAccount_handle() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_channel_favorite_set_t_base_get = VxClientProxyJNI.vx_req_account_channel_favorite_set_t_base_get(this.swigCPtr, this);
        if (vx_req_account_channel_favorite_set_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_channel_favorite_set_t_base_get, false);
    }

    public String getChannel_favorite_data() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_data_get(this.swigCPtr, this);
    }

    public int getChannel_favorite_group_id() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_group_id_get(this.swigCPtr, this);
    }

    public int getChannel_favorite_id() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_id_get(this.swigCPtr, this);
    }

    public String getChannel_favorite_label() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_label_get(this.swigCPtr, this);
    }

    public String getChannel_favorite_uri() {
        return VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_uri_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setChannel_favorite_data(String str) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_data_set(this.swigCPtr, this, str);
    }

    public void setChannel_favorite_group_id(int i) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_group_id_set(this.swigCPtr, this, i);
    }

    public void setChannel_favorite_id(int i) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_id_set(this.swigCPtr, this, i);
    }

    public void setChannel_favorite_label(String str) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_label_set(this.swigCPtr, this, str);
    }

    public void setChannel_favorite_uri(String str) {
        VxClientProxyJNI.vx_req_account_channel_favorite_set_t_channel_favorite_uri_set(this.swigCPtr, this, str);
    }
}
