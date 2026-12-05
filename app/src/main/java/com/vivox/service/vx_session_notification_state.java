package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_session_notification_state {
    public static final vx_session_notification_state session_notification_none = new vx_session_notification_state("session_notification_none", VxClientProxyJNI.session_notification_none_get());
    private static int swigNext = 0;
    private static vx_session_notification_state[] swigValues = {session_notification_none};
    private final String swigName;
    private final int swigValue;

    private vx_session_notification_state(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_session_notification_state(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_session_notification_state(String str, vx_session_notification_state com_vivox_service_vx_session_notification_state) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_session_notification_state.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_session_notification_state swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_session_notification_state.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
