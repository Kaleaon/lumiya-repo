package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_font_type {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_font_type type_none = new vx_font_type("type_none", VxClientProxyJNI.type_none_get());
    public static final vx_font_type type_root = new vx_font_type("type_root", VxClientProxyJNI.type_root_get());
    public static final vx_font_type type_user = new vx_font_type("type_user", VxClientProxyJNI.type_user_get());
    private static vx_font_type[] swigValues = {type_none, type_root, type_user};

    private vx_font_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_font_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_font_type(String str, vx_font_type com_vivox_service_vx_font_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_font_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_font_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_font_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
