package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_session_handle_type {
    public static final vx_session_handle_type session_handle_type_heirarchical_numeric = new vx_session_handle_type("session_handle_type_heirarchical_numeric");
    public static final vx_session_handle_type session_handle_type_heirarchical_unique = new vx_session_handle_type("session_handle_type_heirarchical_unique");
    public static final vx_session_handle_type session_handle_type_legacy = new vx_session_handle_type("session_handle_type_legacy");
    public static final vx_session_handle_type session_handle_type_unique = new vx_session_handle_type("session_handle_type_unique", VxClientProxyJNI.session_handle_type_unique_get());
    private static int swigNext = 0;
    private static vx_session_handle_type[] swigValues = {session_handle_type_unique, session_handle_type_legacy, session_handle_type_heirarchical_numeric, session_handle_type_heirarchical_unique};
    private final String swigName;
    private final int swigValue;

    private vx_session_handle_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_session_handle_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_session_handle_type(String str, vx_session_handle_type com_vivox_service_vx_session_handle_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_session_handle_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_session_handle_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_session_handle_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
