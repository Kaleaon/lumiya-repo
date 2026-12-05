package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzpz;

/* JADX INFO: loaded from: classes3.dex */
public class zzc implements Result {
    private final Status fp;
    private final ArrayMap<zzpz<?>, ConnectionResult> vn;

    public zzc(Status status, ArrayMap<zzpz<?>, ConnectionResult> arrayMap) {
        this.fp = status;
        this.vn = arrayMap;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.fp;
    }
}
