package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_login_state_change_state {
    public static final vx_login_state_change_state login_state_error = new vx_login_state_change_state("login_state_error", VxClientProxyJNI.login_state_error_get());
    public static final vx_login_state_change_state login_state_logged_in = new vx_login_state_change_state("login_state_logged_in", VxClientProxyJNI.login_state_logged_in_get());
    public static final vx_login_state_change_state login_state_logged_out = new vx_login_state_change_state("login_state_logged_out", VxClientProxyJNI.login_state_logged_out_get());
    public static final vx_login_state_change_state login_state_logging_in = new vx_login_state_change_state("login_state_logging_in", VxClientProxyJNI.login_state_logging_in_get());
    public static final vx_login_state_change_state login_state_logging_out = new vx_login_state_change_state("login_state_logging_out", VxClientProxyJNI.login_state_logging_out_get());
    public static final vx_login_state_change_state login_state_resetting = new vx_login_state_change_state("login_state_resetting", VxClientProxyJNI.login_state_resetting_get());
    private static int swigNext = 0;
    private static vx_login_state_change_state[] swigValues = {login_state_logged_out, login_state_logged_in, login_state_logging_in, login_state_logging_out, login_state_resetting, login_state_error};
    private final String swigName;
    private final int swigValue;

    private vx_login_state_change_state(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_login_state_change_state(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_login_state_change_state(String str, vx_login_state_change_state com_vivox_service_vx_login_state_change_state) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_login_state_change_state.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_login_state_change_state swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_login_state_change_state.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
