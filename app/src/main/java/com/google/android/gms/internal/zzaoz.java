package com.google.android.gms.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoz {
    public static void zzbs(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T zzy(T t) {
        if (t == null) {
            throw new NullPointerException();
        }
        return t;
    }
}
