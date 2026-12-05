package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_connector_mode {
    public static final vx_connector_mode connector_mode_legacy = new vx_connector_mode("connector_mode_legacy");
    public static final vx_connector_mode connector_mode_normal = new vx_connector_mode("connector_mode_normal", VxClientProxyJNI.connector_mode_normal_get());
    private static int swigNext = 0;
    private static vx_connector_mode[] swigValues = {connector_mode_normal, connector_mode_legacy};
    private final String swigName;
    private final int swigValue;

    private vx_connector_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_connector_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_connector_mode(String str, vx_connector_mode com_vivox_service_vx_connector_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_connector_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_connector_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_connector_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
