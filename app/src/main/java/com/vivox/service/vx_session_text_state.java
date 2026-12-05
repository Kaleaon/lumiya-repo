package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_session_text_state {
    public static final vx_session_text_state session_text_connected = new vx_session_text_state("session_text_connected");
    public static final vx_session_text_state session_text_connecting = new vx_session_text_state("session_text_connecting");
    public static final vx_session_text_state session_text_disconnected = new vx_session_text_state("session_text_disconnected", VxClientProxyJNI.session_text_disconnected_get());
    public static final vx_session_text_state session_text_disconnecting = new vx_session_text_state("session_text_disconnecting");
    private static int swigNext = 0;
    private static vx_session_text_state[] swigValues = {session_text_disconnected, session_text_connected, session_text_connecting, session_text_disconnecting};
    private final String swigName;
    private final int swigValue;

    private vx_session_text_state(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_session_text_state(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_session_text_state(String str, vx_session_text_state com_vivox_service_vx_session_text_state) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_session_text_state.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_session_text_state swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_session_text_state.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
