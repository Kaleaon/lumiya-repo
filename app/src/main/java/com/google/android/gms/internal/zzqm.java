package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzai;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class zzqm implements zzqq {
    private final zzqr xk;
    private boolean xl = false;

    public zzqm(zzqr zzqrVar) {
        this.xk = zzqrVar;
    }

    private <A extends Api.zzb> void zzf(zzqc.zza<? extends Result, A> zzaVar) throws DeadObjectException {
        this.xk.wV.yc.zzb(zzaVar);
        Api.zze zzeVarZzb = this.xk.wV.zzb((Api.zzc<?>) zzaVar.zzapp());
        if (!zzeVarZzb.isConnected() && this.xk.yl.containsKey(zzaVar.zzapp())) {
            zzaVar.zzz(new Status(17));
            return;
        }
        boolean z = zzeVarZzb instanceof zzai;
        Object objZzavk = zzeVarZzb;
        if (z) {
            objZzavk = ((zzai) zzeVarZzb).zzavk();
        }
        zzaVar.zzb(objZzavk);
    }

    @Override // com.google.android.gms.internal.zzqq
    public void begin() {
    }

    @Override // com.google.android.gms.internal.zzqq
    public void connect() {
        if (this.xl) {
            this.xl = false;
            this.xk.zza(new zzqr.zza(this) { // from class: com.google.android.gms.internal.zzqm.2
                @Override // com.google.android.gms.internal.zzqr.zza
                public void zzari() {
                    zzqm.this.xk.yp.zzn(null);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.zzqq
    public boolean disconnect() {
        if (this.xl) {
            return false;
        }
        if (!this.xk.wV.zzaru()) {
            this.xk.zzi(null);
            return true;
        }
        this.xl = true;
        Iterator<zzrp> it = this.xk.wV.yb.iterator();
        while (it.hasNext()) {
            it.next().zzasu();
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzqq
    public void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.zzqq
    public void onConnectionSuspended(int i) {
        this.xk.zzi(null);
        this.xk.yp.zzc(i, this.xl);
    }

    @Override // com.google.android.gms.internal.zzqq
    public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
    }

    void zzarh() {
        if (this.xl) {
            this.xl = false;
            this.xk.wV.yc.release();
            disconnect();
        }
    }

    @Override // com.google.android.gms.internal.zzqq
    public <A extends Api.zzb, R extends Result, T extends zzqc.zza<R, A>> T zzc(T t) {
        return (T) zzd(t);
    }

    @Override // com.google.android.gms.internal.zzqq
    public <A extends Api.zzb, T extends zzqc.zza<? extends Result, A>> T zzd(T t) {
        try {
            zzf(t);
        } catch (DeadObjectException e) {
            this.xk.zza(new zzqr.zza(this) { // from class: com.google.android.gms.internal.zzqm.1
                @Override // com.google.android.gms.internal.zzqr.zza
                public void zzari() {
                    zzqm.this.onConnectionSuspended(1);
                }
            });
        }
        return t;
    }
}
