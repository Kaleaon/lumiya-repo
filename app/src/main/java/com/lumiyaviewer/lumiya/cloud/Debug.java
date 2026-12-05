package com.lumiyaviewer.lumiya.cloud;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class Debug {
    private static final String LOG_TAG = "LumiyaCloud";

    public static void Log(String s) {
    }

    public static void Printf(String format, Object... args) {
    }

    public static void AlwaysPrintf(String format, Object... args) {
        StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
        StackTraceElement caller = stackTraceElements[3];
        String className = caller.getClassName();
        Log.d(LOG_TAG, "[" + className.substring(className.lastIndexOf(46) + 1) + "::" + caller.getMethodName() + "] " + String.format(format, args));
    }

    public static void Warning(Throwable e) {
    }

    public static boolean isDebugBuild() {
        return false;
    }
}
