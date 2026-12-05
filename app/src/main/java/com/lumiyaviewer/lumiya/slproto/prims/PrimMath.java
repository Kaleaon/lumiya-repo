package com.lumiyaviewer.lumiya.slproto.prims;

import com.lumiyaviewer.lumiya.slproto.types.LLVector3;

/* JADX INFO: loaded from: classes.dex */
public class PrimMath {
    public static final float F_DEG_TO_RAD = 0.017453292f;
    public static final float F_PI = 3.1415927f;

    public static float lerp(float f, float f2, float f3) {
        return ((f2 - f) * f3) + f;
    }

    public static float[] lookAt(LLVector3 lLVector3, LLVector3 lLVector4, LLVector3 lLVector5) {
        LLVector3 lLVector3Sub = LLVector3.sub(lLVector4, lLVector3);
        lLVector3Sub.normVec();
        LLVector3 lLVector6 = new LLVector3(lLVector3Sub);
        lLVector6.setCross(lLVector5);
        return new float[]{lLVector6.x, lLVector5.x, -lLVector3Sub.x, 0.0f, lLVector6.y, lLVector5.y, -lLVector3Sub.y, 0.0f, lLVector6.z, lLVector5.z, -lLVector3Sub.z, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }
}
