package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_session_answer_mode {
    public static final vx_session_answer_mode mode_auto_answer = new vx_session_answer_mode("mode_auto_answer", VxClientProxyJNI.mode_auto_answer_get());
    public static final vx_session_answer_mode mode_busy_answer = new vx_session_answer_mode("mode_busy_answer", VxClientProxyJNI.mode_busy_answer_get());
    public static final vx_session_answer_mode mode_none = new vx_session_answer_mode("mode_none", VxClientProxyJNI.mode_none_get());
    public static final vx_session_answer_mode mode_verify_answer = new vx_session_answer_mode("mode_verify_answer", VxClientProxyJNI.mode_verify_answer_get());
    private static int swigNext = 0;
    private static vx_session_answer_mode[] swigValues = {mode_none, mode_auto_answer, mode_verify_answer, mode_busy_answer};
    private final String swigName;
    private final int swigValue;

    private vx_session_answer_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_session_answer_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_session_answer_mode(String str, vx_session_answer_mode com_vivox_service_vx_session_answer_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_session_answer_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_session_answer_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_session_answer_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
