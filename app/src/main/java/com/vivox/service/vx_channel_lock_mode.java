package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_channel_lock_mode {
    public static final vx_channel_lock_mode channel_lock = new vx_channel_lock_mode("channel_lock");
    public static final vx_channel_lock_mode channel_unlock = new vx_channel_lock_mode("channel_unlock", VxClientProxyJNI.channel_unlock_get());
    private static int swigNext = 0;
    private static vx_channel_lock_mode[] swigValues = {channel_unlock, channel_lock};
    private final String swigName;
    private final int swigValue;

    private vx_channel_lock_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_channel_lock_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_channel_lock_mode(String str, vx_channel_lock_mode com_vivox_service_vx_channel_lock_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_channel_lock_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_channel_lock_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_channel_lock_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
