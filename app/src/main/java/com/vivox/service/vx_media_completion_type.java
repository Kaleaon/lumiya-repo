package com.vivox.service;

/* JADX INFO: loaded from: classes2.dex */
public final class vx_media_completion_type {
    public static final vx_media_completion_type aux_buffer_audio_capture = new vx_media_completion_type("aux_buffer_audio_capture", VxClientProxyJNI.aux_buffer_audio_capture_get());
    public static final vx_media_completion_type aux_buffer_audio_render = new vx_media_completion_type("aux_buffer_audio_render", VxClientProxyJNI.aux_buffer_audio_render_get());
    public static final vx_media_completion_type media_completion_type_none = new vx_media_completion_type("media_completion_type_none", VxClientProxyJNI.media_completion_type_none_get());
    public static final vx_media_completion_type sessiongroup_audio_injection = new vx_media_completion_type("sessiongroup_audio_injection", VxClientProxyJNI.sessiongroup_audio_injection_get());
    private static int swigNext = 0;
    private static vx_media_completion_type[] swigValues = {media_completion_type_none, aux_buffer_audio_capture, aux_buffer_audio_render, sessiongroup_audio_injection};
    private final String swigName;
    private final int swigValue;

    private vx_media_completion_type(String str) {
        this.swigName = str;
        int i = swigNext;
        swigNext = i + 1;
        this.swigValue = i;
    }

    private vx_media_completion_type(String str, int i) {
        this.swigName = str;
        this.swigValue = i;
        swigNext = i + 1;
    }

    private vx_media_completion_type(String str, vx_media_completion_type com_vivox_service_vx_media_completion_type) {
        this.swigName = str;
        this.swigValue = com_vivox_service_vx_media_completion_type.swigValue;
        swigNext = this.swigValue + 1;
    }

    public static vx_media_completion_type swigToEnum(int i) {
        if (i < swigValues.length && i >= 0 && swigValues[i].swigValue == i) {
            return swigValues[i];
        }
        for (int i2 = 0; i2 < swigValues.length; i2++) {
            if (swigValues[i2].swigValue == i) {
                return swigValues[i2];
            }
        }
        throw new IllegalArgumentException("No enum " + vx_media_completion_type.class + " with value " + i);
    }

    public final int swigValue() {
        return this.swigValue;
    }

    public String toString() {
        return this.swigName;
    }
}
