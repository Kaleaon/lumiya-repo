package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_media_type {
    public static final vx_media_type media_type_audio = new vx_media_type("media_type_audio");
    public static final vx_media_type media_type_audiovideo = new vx_media_type("media_type_audiovideo");
    public static final vx_media_type media_type_none = new vx_media_type("media_type_none", VxClientProxyJNI.media_type_none_get());
    public static final vx_media_type media_type_text = new vx_media_type("media_type_text");
    public static final vx_media_type media_type_video = new vx_media_type("media_type_video");
    private static int swigNext = 0;
    private static vx_media_type[] swigValues = {media_type_none, media_type_text, media_type_audio, media_type_video, media_type_audiovideo};
    private final String swigName;
    private final int swigValue;

    private vx_media_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_media_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_media_type(String str, vx_media_type com_vivox_service_vx_media_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_media_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_media_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_media_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
