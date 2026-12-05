package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_termination_status {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_termination_status termination_status_none = new vx_termination_status("termination_status_none", VxClientProxyJNI.termination_status_none_get());
    public static final vx_termination_status termination_status_busy = new vx_termination_status("termination_status_busy");
    public static final vx_termination_status termination_status_decline = new vx_termination_status("termination_status_decline");
    private static vx_termination_status[] swigValues = {termination_status_none, termination_status_busy, termination_status_decline};

    private vx_termination_status(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_termination_status(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_termination_status(String str, vx_termination_status com_vivox_service_vx_termination_status) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_termination_status.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_termination_status swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_termination_status.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
