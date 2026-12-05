package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrd<L> {
    private volatile L mListener;
    private final zza ze;
    private final zzb<L> zf;

    private final class zza extends Handler {
        public zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            com.google.android.gms.common.internal.zzac.zzbs(message.what == 1);
            zzrd.this.zzb((zzc) message.obj);
        }
    }

    public static final class zzb<L> {
        private final L mListener;
        private final String zh;

        private zzb(L l, String str) {
            this.mListener = l;
            this.zh = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zzb)) {
                return false;
            }
            zzb zzbVar = (zzb) obj;
            return this.mListener == zzbVar.mListener && this.zh.equals(zzbVar.zh);
        }

        public int hashCode() {
            return (System.identityHashCode(this.mListener) * 31) + this.zh.hashCode();
        }
    }

    public interface zzc<L> {
        void zzarg();

        void zzt(L l);
    }

    zzrd(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.ze = new zza(looper);
        this.mListener = (L) com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        this.zf = new zzb<>(l, com.google.android.gms.common.internal.zzac.zzhz(str));
    }

    public void clear() {
        this.mListener = null;
    }

    public void zza(zzc<? super L> zzcVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzcVar, "Notifier must not be null");
        this.ze.sendMessage(this.ze.obtainMessage(1, zzcVar));
    }

    @NonNull
    public zzb<L> zzasr() {
        return this.zf;
    }

    void zzb(zzc<? super L> zzcVar) {
        L l = this.mListener;
        if (l == null) {
            zzcVar.zzarg();
            return;
        }
        try {
            zzcVar.zzt(l);
        } catch (RuntimeException e) {
            zzcVar.zzarg();
            throw e;
        }
    }
}
