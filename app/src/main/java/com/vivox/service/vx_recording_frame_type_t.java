package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_recording_frame_type_t {
    public static final vx_recording_frame_type_t VX_RECORDING_FRAME_TYPE_CONTROL = new vx_recording_frame_type_t("VX_RECORDING_FRAME_TYPE_CONTROL", VxClientProxyJNI.VX_RECORDING_FRAME_TYPE_CONTROL_get());
    public static final vx_recording_frame_type_t VX_RECORDING_FRAME_TYPE_DELTA = new vx_recording_frame_type_t("VX_RECORDING_FRAME_TYPE_DELTA", VxClientProxyJNI.VX_RECORDING_FRAME_TYPE_DELTA_get());
    private static int swigNext = 0;
    private static vx_recording_frame_type_t[] swigValues = {VX_RECORDING_FRAME_TYPE_DELTA, VX_RECORDING_FRAME_TYPE_CONTROL};
    private final String swigName;
    private final int swigValue;

    private vx_recording_frame_type_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_recording_frame_type_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_recording_frame_type_t(String str, vx_recording_frame_type_t com_vivox_service_vx_recording_frame_type_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_recording_frame_type_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_recording_frame_type_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_recording_frame_type_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
