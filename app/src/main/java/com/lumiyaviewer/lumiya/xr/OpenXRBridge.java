package com.lumiyaviewer.lumiya.xr;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class OpenXRBridge {
    public static final int XR_SUCCESS = 0;
    private static boolean bridgeLoaded;
    private static boolean loadAttempted;
    private static boolean loaderLoaded;

    public static native int nativeInitLoader(Activity activity);

    public static native int nativeProbeRuntime();

    public static native String nativeRuntimeName();

    private OpenXRBridge() {
    }

    public static synchronized boolean loadLibraries() {
        if (!loadAttempted) {
            loadAttempted = true;
            try {
                System.loadLibrary("openxr_loader");
                loaderLoaded = true;
            } catch (Throwable th) {
                loaderLoaded = false;
            }
            if (loaderLoaded) {
                try {
                    System.loadLibrary("lumiya_xr");
                    bridgeLoaded = true;
                } catch (Throwable th2) {
                    bridgeLoaded = false;
                }
            }
        }
        return bridgeLoaded;
    }

    public static boolean isLoaderLoaded() {
        return loaderLoaded;
    }
}
