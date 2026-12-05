package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_log_type {
    public static final vx_log_type log_to_callback = new vx_log_type("log_to_callback");
    public static final vx_log_type log_to_file = new vx_log_type("log_to_file");
    public static final vx_log_type log_to_file_and_callback = new vx_log_type("log_to_file_and_callback");
    public static final vx_log_type log_to_none = new vx_log_type("log_to_none", VxClientProxyJNI.log_to_none_get());
    private static int swigNext = 0;
    private static vx_log_type[] swigValues = {log_to_none, log_to_file, log_to_callback, log_to_file_and_callback};
    private final String swigName;
    private final int swigValue;

    private vx_log_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_log_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_log_type(String str, vx_log_type com_vivox_service_vx_log_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_log_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_log_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_log_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
