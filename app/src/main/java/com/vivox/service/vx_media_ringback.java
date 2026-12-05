package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_media_ringback {
    public static final vx_media_ringback media_ringback_busy = new vx_media_ringback("media_ringback_busy", VxClientProxyJNI.media_ringback_busy_get());
    public static final vx_media_ringback media_ringback_none = new vx_media_ringback("media_ringback_none", VxClientProxyJNI.media_ringback_none_get());
    public static final vx_media_ringback media_ringback_ringing = new vx_media_ringback("media_ringback_ringing", VxClientProxyJNI.media_ringback_ringing_get());
    private static int swigNext = 0;
    private static vx_media_ringback[] swigValues = {media_ringback_none, media_ringback_ringing, media_ringback_busy};
    private final String swigName;
    private final int swigValue;

    private vx_media_ringback(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_media_ringback(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_media_ringback(String str, vx_media_ringback com_vivox_service_vx_media_ringback) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_media_ringback.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_media_ringback swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_media_ringback.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
