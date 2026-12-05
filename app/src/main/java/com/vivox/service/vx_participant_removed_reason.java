package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_participant_removed_reason {
    public static final vx_participant_removed_reason participant_banned = new vx_participant_removed_reason("participant_banned", VxClientProxyJNI.participant_banned_get());
    public static final vx_participant_removed_reason participant_kicked = new vx_participant_removed_reason("participant_kicked", VxClientProxyJNI.participant_kicked_get());
    public static final vx_participant_removed_reason participant_left = new vx_participant_removed_reason("participant_left", VxClientProxyJNI.participant_left_get());
    public static final vx_participant_removed_reason participant_timeout = new vx_participant_removed_reason("participant_timeout", VxClientProxyJNI.participant_timeout_get());
    private static int swigNext = 0;
    private static vx_participant_removed_reason[] swigValues = {participant_left, participant_timeout, participant_kicked, participant_banned};
    private final String swigName;
    private final int swigValue;

    private vx_participant_removed_reason(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_participant_removed_reason(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_participant_removed_reason(String str, vx_participant_removed_reason com_vivox_service_vx_participant_removed_reason) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_participant_removed_reason.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_participant_removed_reason swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_participant_removed_reason.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
