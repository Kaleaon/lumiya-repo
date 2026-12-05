package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_application_state_notification_type_t {
    private final String swigName;
    private final int swigValue;
    private static int swigNext = 0;
    public static final vx_application_state_notification_type_t vx_application_state_notification_type_after_foreground = new vx_application_state_notification_type_t("vx_application_state_notification_type_after_foreground");
    public static final vx_application_state_notification_type_t vx_application_state_notification_type_before_background = new vx_application_state_notification_type_t("vx_application_state_notification_type_before_background");
    public static final vx_application_state_notification_type_t vx_application_state_notification_type_periodic_background_idle = new vx_application_state_notification_type_t("vx_application_state_notification_type_periodic_background_idle");
    private static vx_application_state_notification_type_t[] swigValues = {vx_application_state_notification_type_before_background, vx_application_state_notification_type_after_foreground, vx_application_state_notification_type_periodic_background_idle};

    private vx_application_state_notification_type_t(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_application_state_notification_type_t(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_application_state_notification_type_t(String str, vx_application_state_notification_type_t com_vivox_service_vx_application_state_notification_type_t) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_application_state_notification_type_t.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_application_state_notification_type_t swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_application_state_notification_type_t.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
