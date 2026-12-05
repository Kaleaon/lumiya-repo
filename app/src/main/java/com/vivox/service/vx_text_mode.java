package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_text_mode {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_text_mode text_mode_disabled = new vx_text_mode("text_mode_disabled", VxClientProxyJNI.text_mode_disabled_get());
    public static final vx_text_mode text_mode_enabled = new vx_text_mode("text_mode_enabled");
    private static vx_text_mode[] swigValues = {text_mode_disabled, text_mode_enabled};

    private vx_text_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_text_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_text_mode(String str, vx_text_mode com_vivox_service_vx_text_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_text_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_text_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_text_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
