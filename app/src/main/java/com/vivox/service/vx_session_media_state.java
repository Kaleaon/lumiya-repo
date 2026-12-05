package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_session_media_state {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_session_media_state session_media_none = new vx_session_media_state("session_media_none", VxClientProxyJNI.session_media_none_get());
    public static final vx_session_media_state session_media_disconnected = new vx_session_media_state("session_media_disconnected");
    public static final vx_session_media_state session_media_connected = new vx_session_media_state("session_media_connected");
    public static final vx_session_media_state session_media_ringing = new vx_session_media_state("session_media_ringing");
    public static final vx_session_media_state session_media_hold = new vx_session_media_state("session_media_hold");
    public static final vx_session_media_state session_media_refer = new vx_session_media_state("session_media_refer");
    public static final vx_session_media_state session_media_connecting = new vx_session_media_state("session_media_connecting");
    public static final vx_session_media_state session_media_disconnecting = new vx_session_media_state("session_media_disconnecting");
    private static vx_session_media_state[] swigValues = {session_media_none, session_media_disconnected, session_media_connected, session_media_ringing, session_media_hold, session_media_refer, session_media_connecting, session_media_disconnecting};

    private vx_session_media_state(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_session_media_state(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_session_media_state(String str, vx_session_media_state com_vivox_service_vx_session_media_state) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_session_media_state.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_session_media_state swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_session_media_state.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
