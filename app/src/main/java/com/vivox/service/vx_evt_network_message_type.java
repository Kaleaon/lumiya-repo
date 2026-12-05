package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_evt_network_message_type {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_evt_network_message_type vx_evt_network_message_type_admin_message = new vx_evt_network_message_type("vx_evt_network_message_type_admin_message", VxClientProxyJNI.vx_evt_network_message_type_admin_message_get());
    public static final vx_evt_network_message_type vx_evt_network_message_type_offline_message = new vx_evt_network_message_type("vx_evt_network_message_type_offline_message", VxClientProxyJNI.vx_evt_network_message_type_offline_message_get());
    public static final vx_evt_network_message_type vx_evt_network_message_type_sessionless_message = new vx_evt_network_message_type("vx_evt_network_message_type_sessionless_message", VxClientProxyJNI.vx_evt_network_message_type_sessionless_message_get());
    private static vx_evt_network_message_type[] swigValues = {vx_evt_network_message_type_offline_message, vx_evt_network_message_type_admin_message, vx_evt_network_message_type_sessionless_message};

    private vx_evt_network_message_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_evt_network_message_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_evt_network_message_type(String str, vx_evt_network_message_type com_vivox_service_vx_evt_network_message_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_evt_network_message_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_evt_network_message_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_evt_network_message_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
