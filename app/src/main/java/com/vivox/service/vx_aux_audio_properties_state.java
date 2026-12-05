package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_aux_audio_properties_state {
    public static final vx_aux_audio_properties_state aux_audio_properties_none = new vx_aux_audio_properties_state("aux_audio_properties_none", VxClientProxyJNI.aux_audio_properties_none_get());
    private static int swigNext = 0;
    private static vx_aux_audio_properties_state[] swigValues = {aux_audio_properties_none};
    private final String swigName;
    private final int swigValue;

    private vx_aux_audio_properties_state(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_aux_audio_properties_state(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_aux_audio_properties_state(String str, vx_aux_audio_properties_state com_vivox_service_vx_aux_audio_properties_state) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_aux_audio_properties_state.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_aux_audio_properties_state swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_aux_audio_properties_state.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
