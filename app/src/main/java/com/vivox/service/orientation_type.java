package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class orientation_type {
    public static final orientation_type orientation_default = new orientation_type("orientation_default", VxClientProxyJNI.orientation_default_get());
    public static final orientation_type orientation_legacy = new orientation_type("orientation_legacy", VxClientProxyJNI.orientation_legacy_get());
    public static final orientation_type orientation_vivox = new orientation_type("orientation_vivox", VxClientProxyJNI.orientation_vivox_get());
    private static int swigNext = 0;
    private static orientation_type[] swigValues = {orientation_default, orientation_legacy, orientation_vivox};
    private final String swigName;
    private final int swigValue;

    private orientation_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private orientation_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private orientation_type(String str, orientation_type com_vivox_service_orientation_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_orientation_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static orientation_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + orientation_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
