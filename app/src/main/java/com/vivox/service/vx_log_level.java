package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_log_level {
    public static final vx_log_level log_debug = new vx_log_level("log_debug");
    public static final vx_log_level log_error = new vx_log_level("log_error", VxClientProxyJNI.log_error_get());
    public static final vx_log_level log_info = new vx_log_level("log_info");
    public static final vx_log_level log_trace = new vx_log_level("log_trace");
    public static final vx_log_level log_warning = new vx_log_level("log_warning");
    private static int swigNext = 0;
    private static vx_log_level[] swigValues = {log_error, log_warning, log_info, log_debug, log_trace};
    private final String swigName;
    private final int swigValue;

    private vx_log_level(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_log_level(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_log_level(String str, vx_log_level com_vivox_service_vx_log_level) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_log_level.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_log_level swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_log_level.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
