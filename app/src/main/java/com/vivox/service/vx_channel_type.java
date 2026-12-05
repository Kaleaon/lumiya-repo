package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_channel_type {
    public static final vx_channel_type channel_type_normal = new vx_channel_type("channel_type_normal", VxClientProxyJNI.channel_type_normal_get());
    public static final vx_channel_type channel_type_positional = new vx_channel_type("channel_type_positional", VxClientProxyJNI.channel_type_positional_get());
    private static int swigNext = 0;
    private static vx_channel_type[] swigValues = {channel_type_normal, channel_type_positional};
    private final String swigName;
    private final int swigValue;

    private vx_channel_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_channel_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_channel_type(String str, vx_channel_type com_vivox_service_vx_channel_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_channel_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_channel_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_channel_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
