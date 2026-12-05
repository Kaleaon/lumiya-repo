package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_sessiongroup_audio_injection_control_type {
    public static final vx_sessiongroup_audio_injection_control_type VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MAX = new vx_sessiongroup_audio_injection_control_type("VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MAX", VxClientProxyJNI.VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MAX_get());
    public static final vx_sessiongroup_audio_injection_control_type VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MIN = new vx_sessiongroup_audio_injection_control_type("VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MIN", VxClientProxyJNI.VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MIN_get());
    public static final vx_sessiongroup_audio_injection_control_type VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_RESTART = new vx_sessiongroup_audio_injection_control_type("VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_RESTART", VxClientProxyJNI.VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_RESTART_get());
    public static final vx_sessiongroup_audio_injection_control_type VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_START = new vx_sessiongroup_audio_injection_control_type("VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_START", VxClientProxyJNI.VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_START_get());
    public static final vx_sessiongroup_audio_injection_control_type VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_STOP = new vx_sessiongroup_audio_injection_control_type("VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_STOP", VxClientProxyJNI.VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_STOP_get());
    private static int swigNext = 0;
    private static vx_sessiongroup_audio_injection_control_type[] swigValues = {VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_STOP, VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_START, VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_RESTART, VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MIN, VX_SESSIONGROUP_AUDIO_INJECTION_CONTROL_MAX};
    private final String swigName;
    private final int swigValue;

    private vx_sessiongroup_audio_injection_control_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_sessiongroup_audio_injection_control_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_sessiongroup_audio_injection_control_type(String str, vx_sessiongroup_audio_injection_control_type com_vivox_service_vx_sessiongroup_audio_injection_control_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_sessiongroup_audio_injection_control_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_sessiongroup_audio_injection_control_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_sessiongroup_audio_injection_control_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
