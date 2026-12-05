package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_subscription_type {
    public static final vx_subscription_type subscription_presence = new vx_subscription_type("subscription_presence", VxClientProxyJNI.subscription_presence_get());
    private static int swigNext = 0;
    private static vx_subscription_type[] swigValues = {subscription_presence};
    private final String swigName;
    private final int swigValue;

    private vx_subscription_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_subscription_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_subscription_type(String str, vx_subscription_type com_vivox_service_vx_subscription_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_subscription_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_subscription_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_subscription_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
