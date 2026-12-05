package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_sessiongroup_type {
    public static final vx_sessiongroup_type sessiongroup_type_normal = new vx_sessiongroup_type("sessiongroup_type_normal", VxClientProxyJNI.sessiongroup_type_normal_get());
    public static final vx_sessiongroup_type sessiongroup_type_playback = new vx_sessiongroup_type("sessiongroup_type_playback", VxClientProxyJNI.sessiongroup_type_playback_get());
    private static int swigNext = 0;
    private static vx_sessiongroup_type[] swigValues = {sessiongroup_type_normal, sessiongroup_type_playback};
    private final String swigName;
    private final int swigValue;

    private vx_sessiongroup_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_sessiongroup_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_sessiongroup_type(String str, vx_sessiongroup_type com_vivox_service_vx_sessiongroup_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_sessiongroup_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_sessiongroup_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_sessiongroup_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
