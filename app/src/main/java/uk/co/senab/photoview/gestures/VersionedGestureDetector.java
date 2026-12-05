package uk.co.senab.photoview.gestures;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class VersionedGestureDetector {
    public static GestureDetector newInstance(Context context, OnGestureListener onGestureListener) {
        GestureDetector cupcakeGestureDetector;
        int i = Build.VERSION.SDK_INT;
        if (i >= 5) {
            cupcakeGestureDetector = i >= 8 ? new FroyoGestureDetector(context) : new EclairGestureDetector(context);
        } else {
            cupcakeGestureDetector = new CupcakeGestureDetector(context);
        }
        cupcakeGestureDetector.setOnGestureListener(onGestureListener);
        return cupcakeGestureDetector;
    }
}
