package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_req_account_channel_create_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_req_account_channel_create_t() {
        this(VxClientProxyJNI.new_vx_req_account_channel_create_t(), true);
    }

    protected vx_req_account_channel_create_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_req_account_channel_create_t com_vivox_service_vx_req_account_channel_create_t) {
        if (com_vivox_service_vx_req_account_channel_create_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_req_account_channel_create_t.swigCPtr;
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
        return VxClientProxyJNI.vx_req_account_channel_create_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_req_base_t getBase() {
        long vx_req_account_channel_create_t_base_get = VxClientProxyJNI.vx_req_account_channel_create_t_base_get(this.swigCPtr, this);
        if (vx_req_account_channel_create_t_base_get == 0) {
            return null;
        }
        return new vx_req_base_t(vx_req_account_channel_create_t_base_get, false);
    }

    public int getCapacity() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_capacity_get(this.swigCPtr, this);
    }

    public String getChannel_desc() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_channel_desc_get(this.swigCPtr, this);
    }

    public vx_channel_mode getChannel_mode() {
        return vx_channel_mode.swigToEnum(VxClientProxyJNI.vx_req_account_channel_create_t_channel_mode_get(this.swigCPtr, this));
    }

    public String getChannel_name() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_channel_name_get(this.swigCPtr, this);
    }

    public vx_channel_type getChannel_type() {
        return vx_channel_type.swigToEnum(VxClientProxyJNI.vx_req_account_channel_create_t_channel_type_get(this.swigCPtr, this));
    }

    public int getClamping_dist() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_clamping_dist_get(this.swigCPtr, this);
    }

    public int getDist_model() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_dist_model_get(this.swigCPtr, this);
    }

    public int getEncrypt_audio() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_encrypt_audio_get(this.swigCPtr, this);
    }

    public double getMax_gain() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_max_gain_get(this.swigCPtr, this);
    }

    public int getMax_participants() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_max_participants_get(this.swigCPtr, this);
    }

    public int getMax_range() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_max_range_get(this.swigCPtr, this);
    }

    public String getProtected_password() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_protected_password_get(this.swigCPtr, this);
    }

    public double getRoll_off() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_roll_off_get(this.swigCPtr, this);
    }

    public int getSet_persistent() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_set_persistent_get(this.swigCPtr, this);
    }

    public int getSet_protected() {
        return VxClientProxyJNI.vx_req_account_channel_create_t_set_protected_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_req_account_channel_create_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_req_base_t com_vivox_service_vx_req_base_t) {
        VxClientProxyJNI.vx_req_account_channel_create_t_base_set(this.swigCPtr, this, vx_req_base_t.getCPtr(com_vivox_service_vx_req_base_t), com_vivox_service_vx_req_base_t);
    }

    public void setCapacity(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_capacity_set(this.swigCPtr, this, i);
    }

    public void setChannel_desc(String str) {
        VxClientProxyJNI.vx_req_account_channel_create_t_channel_desc_set(this.swigCPtr, this, str);
    }

    public void setChannel_mode(vx_channel_mode com_vivox_service_vx_channel_mode) {
        VxClientProxyJNI.vx_req_account_channel_create_t_channel_mode_set(this.swigCPtr, this, com_vivox_service_vx_channel_mode.swigValue());
    }

    public void setChannel_name(String str) {
        VxClientProxyJNI.vx_req_account_channel_create_t_channel_name_set(this.swigCPtr, this, str);
    }

    public void setChannel_type(vx_channel_type com_vivox_service_vx_channel_type) {
        VxClientProxyJNI.vx_req_account_channel_create_t_channel_type_set(this.swigCPtr, this, com_vivox_service_vx_channel_type.swigValue());
    }

    public void setClamping_dist(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_clamping_dist_set(this.swigCPtr, this, i);
    }

    public void setDist_model(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_dist_model_set(this.swigCPtr, this, i);
    }

    public void setEncrypt_audio(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_encrypt_audio_set(this.swigCPtr, this, i);
    }

    public void setMax_gain(double d) {
        VxClientProxyJNI.vx_req_account_channel_create_t_max_gain_set(this.swigCPtr, this, d);
    }

    public void setMax_participants(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_max_participants_set(this.swigCPtr, this, i);
    }

    public void setMax_range(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_max_range_set(this.swigCPtr, this, i);
    }

    public void setProtected_password(String str) {
        VxClientProxyJNI.vx_req_account_channel_create_t_protected_password_set(this.swigCPtr, this, str);
    }

    public void setRoll_off(double d) {
        VxClientProxyJNI.vx_req_account_channel_create_t_roll_off_set(this.swigCPtr, this, d);
    }

    public void setSet_persistent(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_set_persistent_set(this.swigCPtr, this, i);
    }

    public void setSet_protected(int i) {
        VxClientProxyJNI.vx_req_account_channel_create_t_set_protected_set(this.swigCPtr, this, i);
    }
}
