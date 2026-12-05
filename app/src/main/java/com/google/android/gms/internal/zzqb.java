package com.google.android.gms.internal;

import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqb extends zzqe<com.google.android.gms.common.api.zzc> {
    private int wv;
    private boolean ww;

    private void zza(ConnectionResult connectionResult) {
        SimpleArrayMap simpleArrayMap = null;
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= simpleArrayMap.size()) {
                return;
            }
            zza((zzpz) simpleArrayMap.keyAt(i2), connectionResult);
            i = i2 + 1;
        }
    }

    public void zza(zzpz<?> zzpzVar, ConnectionResult connectionResult) {
        Object obj = null;
        synchronized (obj) {
            SimpleArrayMap simpleArrayMap = null;
            try {
                simpleArrayMap.put(zzpzVar, connectionResult);
                this.wv--;
                if (!connectionResult.isSuccess()) {
                    this.ww = true;
                }
                if (this.wv == 0) {
                    Status status = this.ww ? new Status(13) : Status.vY;
                    SimpleArrayMap simpleArrayMap2 = null;
                    zzc(simpleArrayMap2.size() == 1 ? new com.google.android.gms.common.api.zzb(status, null) : new com.google.android.gms.common.api.zzc(status, null));
                }
                Object obj2 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Set<zzpz<?>> zzaqm() {
        Map map = null;
        return map.keySet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzqe
    /* JADX INFO: renamed from: zzy, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.common.api.zzc zzc(Status status) {
        Object obj = null;
        synchronized (obj) {
            try {
                zza(new ConnectionResult(8));
                SimpleArrayMap simpleArrayMap = null;
                com.google.android.gms.common.api.zzc zzbVar = simpleArrayMap.size() == 1 ? new com.google.android.gms.common.api.zzb(status, null) : new com.google.android.gms.common.api.zzc(status, null);
                Object obj2 = null;
                return zzbVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
