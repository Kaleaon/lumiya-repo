package com.google.android.gms.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public class zzrf extends zzqd {
    private TaskCompletionSource<Void> wh;

    private zzrf(zzrb zzrbVar) {
        super(zzrbVar);
        this.wh = new TaskCompletionSource<>();
        this.yY.zza("GmsAvailabilityHelper", this);
    }

    public static zzrf zzu(Activity activity) {
        zzrb zzrbVarZzs = zzs(activity);
        zzrf zzrfVar = (zzrf) zzrbVarZzs.zza("GmsAvailabilityHelper", zzrf.class);
        if (zzrfVar == null) {
            return new zzrf(zzrbVarZzs);
        }
        if (!zzrfVar.wh.getTask().isComplete()) {
            return zzrfVar;
        }
        zzrfVar.wh = new TaskCompletionSource<>();
        return zzrfVar;
    }

    public Task<Void> getTask() {
        return this.wh.getTask();
    }

    @Override // com.google.android.gms.internal.zzra
    public void onDestroy() {
        super.onDestroy();
        this.wh.setException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zza(ConnectionResult connectionResult, int i) {
        this.wh.setException(com.google.android.gms.common.internal.zzb.zzl(connectionResult));
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zzaqk() {
        int iIsGooglePlayServicesAvailable = this.vP.isGooglePlayServicesAvailable(this.yY.zzasq());
        if (iIsGooglePlayServicesAvailable == 0) {
            this.wh.setResult(null);
        } else {
            zzk(new ConnectionResult(iIsGooglePlayServicesAvailable, null));
        }
    }

    public void zzk(ConnectionResult connectionResult) {
        zzb(connectionResult, 0);
    }
}
