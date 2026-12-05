package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_notification_type {
    public static final vx_notification_type notification_hand_lowered = new vx_notification_type("notification_hand_lowered", VxClientProxyJNI.notification_hand_lowered_get());
    public static final vx_notification_type notification_hand_raised = new vx_notification_type("notification_hand_raised", VxClientProxyJNI.notification_hand_raised_get());
    public static final vx_notification_type notification_max = new vx_notification_type("notification_max", VxClientProxyJNI.notification_max_get());
    public static final vx_notification_type notification_min = new vx_notification_type("notification_min", VxClientProxyJNI.notification_min_get());
    public static final vx_notification_type notification_not_typing = new vx_notification_type("notification_not_typing", VxClientProxyJNI.notification_not_typing_get());
    public static final vx_notification_type notification_typing = new vx_notification_type("notification_typing", VxClientProxyJNI.notification_typing_get());
    private static int swigNext = 0;
    private static vx_notification_type[] swigValues = {notification_not_typing, notification_typing, notification_hand_lowered, notification_hand_raised, notification_min, notification_max};
    private final String swigName;
    private final int swigValue;

    private vx_notification_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_notification_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_notification_type(String str, vx_notification_type com_vivox_service_vx_notification_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_notification_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_notification_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_notification_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
