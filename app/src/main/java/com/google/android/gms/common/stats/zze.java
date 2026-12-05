package com.google.android.gms.common.stats;

import android.os.SystemClock;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import com.lumiyaviewer.lumiya.render.avatar.AnimationSequenceInfo;

/* JADX INFO: loaded from: classes3.dex */
public class zze {
    private final long Ev;
    private final int Ew;
    private final SimpleArrayMap<String, Long> Ex;

    public zze() {
        this.Ev = AnimationSequenceInfo.MAX_ANIMATION_LENGTH;
        this.Ew = 10;
        this.Ex = new SimpleArrayMap<>(10);
    }

    public zze(int i, long j) {
        this.Ev = j;
        this.Ew = i;
        this.Ex = new SimpleArrayMap<>();
    }

    private void zze(long j, long j2) {
        for (int size = this.Ex.size() - 1; size >= 0; size--) {
            if (j2 - this.Ex.valueAt(size).longValue() > j) {
                this.Ex.removeAt(size);
            }
        }
    }

    public Long zzif(String str) {
        Long lPut;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.Ev;
        synchronized (this) {
            while (this.Ex.size() >= this.Ew) {
                zze(j, jElapsedRealtime);
                j /= 2;
                Log.w("ConnectionTracker", new StringBuilder(94).append("The max capacity ").append(this.Ew).append(" is not enough. Current durationThreshold is: ").append(j).toString());
            }
            lPut = this.Ex.put(str, Long.valueOf(jElapsedRealtime));
        }
        return lPut;
    }

    public boolean zzig(String str) {
        boolean z;
        synchronized (this) {
            z = this.Ex.remove(str) != null;
        }
        return z;
    }
}
