package com.google.android.gms.tasks;

import android.support.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
class zzg<TResult> {
    private Queue<zzf<TResult>> aJF;
    private boolean aJG;
    private final Object zzakd = new Object();

    zzg() {
    }

    public void zza(@NonNull Task<TResult> task) {
        zzf<TResult> zzfVarPoll;
        synchronized (this.zzakd) {
            if (this.aJF == null || this.aJG) {
                return;
            }
            this.aJG = true;
            while (true) {
                synchronized (this.zzakd) {
                    zzfVarPoll = this.aJF.poll();
                    if (zzfVarPoll == null) {
                        this.aJG = false;
                        return;
                    }
                }
                zzfVarPoll.onComplete(task);
            }
        }
    }

    public void zza(@NonNull zzf<TResult> zzfVar) {
        synchronized (this.zzakd) {
            if (this.aJF == null) {
                this.aJF = new ArrayDeque();
            }
            this.aJF.add(zzfVar);
        }
    }
}
