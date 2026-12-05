package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public class vx_resp_account_channel_get_participants_t {
    protected boolean swigCMemOwn;
    private long swigCPtr;

    public vx_resp_account_channel_get_participants_t() {
        this(VxClientProxyJNI.new_vx_resp_account_channel_get_participants_t(), true);
    }

    protected vx_resp_account_channel_get_participants_t(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(vx_resp_account_channel_get_participants_t com_vivox_service_vx_resp_account_channel_get_participants_t) {
        if (com_vivox_service_vx_resp_account_channel_get_participants_t == null) {
            return 0L;
        }
        return com_vivox_service_vx_resp_account_channel_get_participants_t.swigCPtr;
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
        long vx_resp_account_channel_get_participants_t_base_get = VxClientProxyJNI.vx_resp_account_channel_get_participants_t_base_get(this.swigCPtr, this);
        if (vx_resp_account_channel_get_participants_t_base_get == 0) {
            return null;
        }
        return new vx_resp_base_t(vx_resp_account_channel_get_participants_t_base_get, false);
    }

    public int getFrom() {
        return VxClientProxyJNI.vx_resp_account_channel_get_participants_t_from_get(this.swigCPtr, this);
    }

    public int getPage() {
        return VxClientProxyJNI.vx_resp_account_channel_get_participants_t_page_get(this.swigCPtr, this);
    }

    public int getParticipant_count() {
        return VxClientProxyJNI.vx_resp_account_channel_get_participants_t_participant_count_get(this.swigCPtr, this);
    }

    public SWIGTYPE_p_p_vx_participant getParticipants() {
        long vx_resp_account_channel_get_participants_t_participants_get = VxClientProxyJNI.vx_resp_account_channel_get_participants_t_participants_get(this.swigCPtr, this);
        if (vx_resp_account_channel_get_participants_t_participants_get == 0) {
            return null;
        }
        return new SWIGTYPE_p_p_vx_participant(vx_resp_account_channel_get_participants_t_participants_get, false);
    }

    public int getTo() {
        return VxClientProxyJNI.vx_resp_account_channel_get_participants_t_to_get(this.swigCPtr, this);
    }

    public int getTotal() {
        return VxClientProxyJNI.vx_resp_account_channel_get_participants_t_total_get(this.swigCPtr, this);
    }

    public void setBase(vx_resp_base_t com_vivox_service_vx_resp_base_t) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_base_set(this.swigCPtr, this, vx_resp_base_t.getCPtr(com_vivox_service_vx_resp_base_t), com_vivox_service_vx_resp_base_t);
    }

    public void setFrom(int i) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_from_set(this.swigCPtr, this, i);
    }

    public void setPage(int i) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_page_set(this.swigCPtr, this, i);
    }

    public void setParticipant_count(int i) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_participant_count_set(this.swigCPtr, this, i);
    }

    public void setParticipants(SWIGTYPE_p_p_vx_participant sWIGTYPE_p_p_vx_participant) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_participants_set(this.swigCPtr, this, SWIGTYPE_p_p_vx_participant.getCPtr(sWIGTYPE_p_p_vx_participant));
    }

    public void setTo(int i) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_to_set(this.swigCPtr, this, i);
    }

    public void setTotal(int i) {
        VxClientProxyJNI.vx_resp_account_channel_get_participants_t_total_set(this.swigCPtr, this, i);
    }
}
