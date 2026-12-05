package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_font_status {
    public static final vx_font_status status_free = new vx_font_status("status_free", VxClientProxyJNI.status_free_get());
    public static final vx_font_status status_none = new vx_font_status("status_none", VxClientProxyJNI.status_none_get());
    public static final vx_font_status status_not_free = new vx_font_status("status_not_free", VxClientProxyJNI.status_not_free_get());
    private static int swigNext = 0;
    private static vx_font_status[] swigValues = {status_none, status_free, status_not_free};
    private final String swigName;
    private final int swigValue;

    private vx_font_status(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_font_status(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_font_status(String str, vx_font_status com_vivox_service_vx_font_status) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_font_status.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_font_status swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_font_status.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
