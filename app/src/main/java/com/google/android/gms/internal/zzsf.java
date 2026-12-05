package com.google.android.gms.internal;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class zzsf implements ThreadFactory {
    private final String Ff;
    private final AtomicInteger Fg;
    private final ThreadFactory Fh;
    private final int mPriority;

    public zzsf(String str) {
        this(str, 0);
    }

    public zzsf(String str, int i) {
        this.Fg = new AtomicInteger();
        this.Fh = Executors.defaultThreadFactory();
        this.Ff = (String) com.google.android.gms.common.internal.zzac.zzb(str, "Name must not be null");
        this.mPriority = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.Fh.newThread(new zzsg(runnable, this.mPriority));
        String str = this.Ff;
        threadNewThread.setName(new StringBuilder(String.valueOf(str).length() + 13).append(str).append("[").append(this.Fg.getAndIncrement()).append("]").toString());
        return threadNewThread;
    }
}
