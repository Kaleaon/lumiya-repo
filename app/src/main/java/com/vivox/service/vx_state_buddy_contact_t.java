package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_state_buddy_contact_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_state_buddy_contact_t() {
        this(VxClientProxyJNI.new_vx_state_buddy_contact_t(), true);
    }

    protected vx_state_buddy_contact_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_state_buddy_contact_t com_vivox_service_vx_state_buddy_contact_t) {
        if (com_vivox_service_vx_state_buddy_contact_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_state_buddy_contact_t.swigCPtr;
    }

    public synchronized void delete() {
        if (this.swigCPtr == 0 || !this.swigCMemOwn) {
            this.swigCPtr = 0L;
        } else {
            this.swigCMemOwn = false;
            throw new UnsupportedOperationException("C++ destructor does not have public access");
        }
    }

    public String getApplication() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_application_get(this.swigCPtr, this);
    }

    public String getContact() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_contact_get(this.swigCPtr, this);
    }

    public String getCustom_message() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_custom_message_get(this.swigCPtr, this);
    }

    public String getDisplay_name() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_display_name_get(this.swigCPtr, this);
    }

    public String getId() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_id_get(this.swigCPtr, this);
    }

    public vx_buddy_presence_state getPresence() {
        return vx_buddy_presence_state.swigToEnum(VxClientProxyJNI.vx_state_buddy_contact_t_presence_get(this.swigCPtr, this));
    }

    public String getPriority() {
        return VxClientProxyJNI.vx_state_buddy_contact_t_priority_get(this.swigCPtr, this);
    }

    public void setApplication(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_application_set(this.swigCPtr, this, str);
    }

    public void setContact(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_contact_set(this.swigCPtr, this, str);
    }

    public void setCustom_message(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_custom_message_set(this.swigCPtr, this, str);
    }

    public void setDisplay_name(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_display_name_set(this.swigCPtr, this, str);
    }

    public void setId(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_id_set(this.swigCPtr, this, str);
    }

    public void setPresence(vx_buddy_presence_state com_vivox_service_vx_buddy_presence_state) {
        VxClientProxyJNI.vx_state_buddy_contact_t_presence_set(this.swigCPtr, this, com_vivox_service_vx_buddy_presence_state.swigValue());
    }

    public void setPriority(String str) {
        VxClientProxyJNI.vx_state_buddy_contact_t_priority_set(this.swigCPtr, this, str);
    }
}
