package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_sessiongroup_playback_mode {
    public static final vx_sessiongroup_playback_mode VX_SESSIONGROUP_PLAYBACK_MODE_NORMAL = new vx_sessiongroup_playback_mode("VX_SESSIONGROUP_PLAYBACK_MODE_NORMAL", VxClientProxyJNI.VX_SESSIONGROUP_PLAYBACK_MODE_NORMAL_get());
    public static final vx_sessiongroup_playback_mode VX_SESSIONGROUP_PLAYBACK_MODE_VOX = new vx_sessiongroup_playback_mode("VX_SESSIONGROUP_PLAYBACK_MODE_VOX", VxClientProxyJNI.VX_SESSIONGROUP_PLAYBACK_MODE_VOX_get());
    private static int swigNext = 0;
    private static vx_sessiongroup_playback_mode[] swigValues = {VX_SESSIONGROUP_PLAYBACK_MODE_NORMAL, VX_SESSIONGROUP_PLAYBACK_MODE_VOX};
    private final String swigName;
    private final int swigValue;

    private vx_sessiongroup_playback_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_sessiongroup_playback_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_sessiongroup_playback_mode(String str, vx_sessiongroup_playback_mode com_vivox_service_vx_sessiongroup_playback_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_sessiongroup_playback_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_sessiongroup_playback_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_sessiongroup_playback_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
