package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_participant_diagnostic_state_t {
    public static final vx_participant_diagnostic_state_t participant_diagnostic_state_speaking_while_mic_muted = new vx_participant_diagnostic_state_t("participant_diagnostic_state_speaking_while_mic_muted", VxClientProxyJNI.participant_diagnostic_state_speaking_while_mic_muted_get());
    public static final vx_participant_diagnostic_state_t participant_diagnostic_state_speaking_while_mic_volume_zero = new vx_participant_diagnostic_state_t("participant_diagnostic_state_speaking_while_mic_volume_zero", VxClientProxyJNI.participant_diagnostic_state_speaking_while_mic_volume_zero_get());
    private static int swigNext = 0;
    private static vx_participant_diagnostic_state_t[] swigValues = {participant_diagnostic_state_speaking_while_mic_muted, participant_diagnostic_state_speaking_while_mic_volume_zero};
    private final String swigName;
    private final int swigValue;

    private vx_participant_diagnostic_state_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_participant_diagnostic_state_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_participant_diagnostic_state_t(String str, vx_participant_diagnostic_state_t com_vivox_service_vx_participant_diagnostic_state_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_participant_diagnostic_state_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_participant_diagnostic_state_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_participant_diagnostic_state_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
