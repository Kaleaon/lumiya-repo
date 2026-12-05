package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_device_type_t {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_device_type_t vx_device_type_default_system = new vx_device_type_t("vx_device_type_default_system", VxClientProxyJNI.vx_device_type_default_system_get());
    public static final vx_device_type_t vx_device_type_null = new vx_device_type_t("vx_device_type_null", VxClientProxyJNI.vx_device_type_null_get());
    public static final vx_device_type_t vx_device_type_specific_device = new vx_device_type_t("vx_device_type_specific_device", VxClientProxyJNI.vx_device_type_specific_device_get());
    private static vx_device_type_t[] swigValues = {vx_device_type_specific_device, vx_device_type_default_system, vx_device_type_null};

    private vx_device_type_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_device_type_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_device_type_t(String str, vx_device_type_t com_vivox_service_vx_device_type_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_device_type_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_device_type_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_device_type_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
