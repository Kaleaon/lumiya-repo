package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_channel_mode {
    public static final vx_channel_mode channel_mode_auditorium = new vx_channel_mode("channel_mode_auditorium", VxClientProxyJNI.channel_mode_auditorium_get());
    public static final vx_channel_mode channel_mode_lecture = new vx_channel_mode("channel_mode_lecture", VxClientProxyJNI.channel_mode_lecture_get());
    public static final vx_channel_mode channel_mode_none = new vx_channel_mode("channel_mode_none", VxClientProxyJNI.channel_mode_none_get());
    public static final vx_channel_mode channel_mode_normal = new vx_channel_mode("channel_mode_normal", VxClientProxyJNI.channel_mode_normal_get());
    public static final vx_channel_mode channel_mode_open = new vx_channel_mode("channel_mode_open", VxClientProxyJNI.channel_mode_open_get());
    public static final vx_channel_mode channel_mode_presentation = new vx_channel_mode("channel_mode_presentation", VxClientProxyJNI.channel_mode_presentation_get());
    private static int swigNext = 0;
    private static vx_channel_mode[] swigValues = {channel_mode_none, channel_mode_normal, channel_mode_presentation, channel_mode_lecture, channel_mode_open, channel_mode_auditorium};
    private final String swigName;
    private final int swigValue;

    private vx_channel_mode(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_channel_mode(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_channel_mode(String str, vx_channel_mode com_vivox_service_vx_channel_mode) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_channel_mode.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_channel_mode swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_channel_mode.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
