package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_diagnostic_dump_level {
    public static final vx_diagnostic_dump_level diagnostic_dump_level_all = new vx_diagnostic_dump_level("diagnostic_dump_level_all", VxClientProxyJNI.diagnostic_dump_level_all_get());
    public static final vx_diagnostic_dump_level diagnostic_dump_level_sessions = new vx_diagnostic_dump_level("diagnostic_dump_level_sessions");
    private static int swigNext = 0;
    private static vx_diagnostic_dump_level[] swigValues = {diagnostic_dump_level_all, diagnostic_dump_level_sessions};
    private final String swigName;
    private final int swigValue;

    private vx_diagnostic_dump_level(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_diagnostic_dump_level(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_diagnostic_dump_level(String str, vx_diagnostic_dump_level com_vivox_service_vx_diagnostic_dump_level) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_diagnostic_dump_level.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_diagnostic_dump_level swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_diagnostic_dump_level.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
