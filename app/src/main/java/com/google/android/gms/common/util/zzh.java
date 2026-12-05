package com.google.android.gms.common.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh implements zze {
    private static zzh EK;

    public static synchronized zze zzaxj() {
        if (EK == null) {
            EK = new zzh();
        }
        return EK;
    }

    @Override // com.google.android.gms.common.util.zze
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.zze
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.zze
    public long nanoTime() {
        return System.nanoTime();
    }
}
