package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.internal.zzpz;

/* JADX INFO: loaded from: classes3.dex */
public class zzb extends zzc {
    private final ConnectionResult vm;

    public zzb(Status status, ArrayMap<zzpz<?>, ConnectionResult> arrayMap) {
        super(status, arrayMap);
        this.vm = arrayMap.get(arrayMap.keyAt(0));
    }
}
