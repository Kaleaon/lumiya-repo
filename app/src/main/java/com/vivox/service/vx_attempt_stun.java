package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_attempt_stun {
    public static final vx_attempt_stun attempt_stun_off = new vx_attempt_stun("attempt_stun_off");
    public static final vx_attempt_stun attempt_stun_on = new vx_attempt_stun("attempt_stun_on");
    public static final vx_attempt_stun attempt_stun_unspecified = new vx_attempt_stun("attempt_stun_unspecified");
    private static int swigNext = 0;
    private static vx_attempt_stun[] swigValues = {attempt_stun_unspecified, attempt_stun_on, attempt_stun_off};
    private final String swigName;
    private final int swigValue;

    private vx_attempt_stun(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_attempt_stun(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_attempt_stun(String str, vx_attempt_stun com_vivox_service_vx_attempt_stun) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_attempt_stun.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_attempt_stun swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_attempt_stun.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
