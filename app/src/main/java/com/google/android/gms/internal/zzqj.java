package com.google.android.gms.internal;

import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqj<L> implements zzrd.zzc<L> {
    private final DataHolder xi;

    protected zzqj(DataHolder dataHolder) {
        this.xi = dataHolder;
    }

    protected abstract void zza(L l, DataHolder dataHolder);

    @Override // com.google.android.gms.internal.zzrd.zzc
    public void zzarg() {
        if (this.xi != null) {
            this.xi.close();
        }
    }

    @Override // com.google.android.gms.internal.zzrd.zzc
    public final void zzt(L l) {
        zza(l, this.xi);
    }
}
