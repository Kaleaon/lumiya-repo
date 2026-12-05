package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_evt_network_message_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_evt_network_message_t() {
        this(VxClientProxyJNI.new_vx_evt_network_message_t(), true);
    }

    protected vx_evt_network_message_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_evt_network_message_t com_vivox_service_vx_evt_network_message_t) {
        if (com_vivox_service_vx_evt_network_message_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_evt_network_message_t.swigCPtr;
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
        return VxClientProxyJNI.vx_evt_network_message_t_account_handle_get(this.swigCPtr, this);
    }

    public vx_evt_base_t getBase() {
        long vx_evt_network_message_t_base_get = VxClientProxyJNI.vx_evt_network_message_t_base_get(this.swigCPtr, this);
        if (vx_evt_network_message_t_base_get == 0) {
            return null;
        }
        return new vx_evt_base_t(vx_evt_network_message_t_base_get, false);
    }

    public String getContent() {
        return VxClientProxyJNI.vx_evt_network_message_t_content_get(this.swigCPtr, this);
    }

    public String getContent_type() {
        return VxClientProxyJNI.vx_evt_network_message_t_content_type_get(this.swigCPtr, this);
    }

    public vx_evt_network_message_type getNetwork_message_type() {
        return vx_evt_network_message_type.swigToEnum(VxClientProxyJNI.vx_evt_network_message_t_network_message_type_get(this.swigCPtr, this));
    }

    public String getReceiver_alias_username() {
        return VxClientProxyJNI.vx_evt_network_message_t_receiver_alias_username_get(this.swigCPtr, this);
    }

    public String getSender_alias_username() {
        return VxClientProxyJNI.vx_evt_network_message_t_sender_alias_username_get(this.swigCPtr, this);
    }

    public String getSender_display_name() {
        return VxClientProxyJNI.vx_evt_network_message_t_sender_display_name_get(this.swigCPtr, this);
    }

    public String getSender_uri() {
        return VxClientProxyJNI.vx_evt_network_message_t_sender_uri_get(this.swigCPtr, this);
    }

    public void setAccount_handle(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_account_handle_set(this.swigCPtr, this, str);
    }

    public void setBase(vx_evt_base_t com_vivox_service_vx_evt_base_t) {
        VxClientProxyJNI.vx_evt_network_message_t_base_set(this.swigCPtr, this, vx_evt_base_t.getCPtr(com_vivox_service_vx_evt_base_t), com_vivox_service_vx_evt_base_t);
    }

    public void setContent(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_content_set(this.swigCPtr, this, str);
    }

    public void setContent_type(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_content_type_set(this.swigCPtr, this, str);
    }

    public void setNetwork_message_type(vx_evt_network_message_type com_vivox_service_vx_evt_network_message_type) {
        VxClientProxyJNI.vx_evt_network_message_t_network_message_type_set(this.swigCPtr, this, com_vivox_service_vx_evt_network_message_type.swigValue());
    }

    public void setReceiver_alias_username(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_receiver_alias_username_set(this.swigCPtr, this, str);
    }

    public void setSender_alias_username(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_sender_alias_username_set(this.swigCPtr, this, str);
    }

    public void setSender_display_name(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_sender_display_name_set(this.swigCPtr, this, str);
    }

    public void setSender_uri(String str) {
        VxClientProxyJNI.vx_evt_network_message_t_sender_uri_set(this.swigCPtr, this, str);
    }
}
