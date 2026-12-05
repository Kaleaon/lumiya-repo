package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_participant_type {
    public static final vx_participant_type part_focus = new vx_participant_type("part_focus", VxClientProxyJNI.part_focus_get());
    public static final vx_participant_type part_moderator = new vx_participant_type("part_moderator", VxClientProxyJNI.part_moderator_get());
    public static final vx_participant_type part_user = new vx_participant_type("part_user", VxClientProxyJNI.part_user_get());
    public static final vx_participant_type participant_moderator = new vx_participant_type("participant_moderator", VxClientProxyJNI.participant_moderator_get());
    public static final vx_participant_type participant_owner = new vx_participant_type("participant_owner", VxClientProxyJNI.participant_owner_get());
    public static final vx_participant_type participant_user = new vx_participant_type("participant_user", VxClientProxyJNI.participant_user_get());
    private static int swigNext = 0;
    private static vx_participant_type[] swigValues = {participant_user, part_user, participant_moderator, part_moderator, participant_owner, part_focus};
    private final String swigName;
    private final int swigValue;

    private vx_participant_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_participant_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_participant_type(String str, vx_participant_type com_vivox_service_vx_participant_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_participant_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_participant_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_participant_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
