package com.google.android.gms.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class zzqi extends zzqd {
    @Override // com.google.android.gms.internal.zzqd, com.google.android.gms.internal.zzra
    public void onStop() {
        zzqt zzqtVar = null;
        com.google.android.gms.common.util.zza zzaVar = null;
        super.onStop();
        Iterator it = ((com.google.android.gms.common.util.zza) null).iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.common.api.zzd) it.next()).release();
        }
        zzaVar.clear();
        zzqtVar.zza(this);
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zza(ConnectionResult connectionResult, int i) {
        zzqt zzqtVar = null;
        zzqtVar.zza(connectionResult, i);
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zzaqk() {
        zzqt zzqtVar = null;
        zzqtVar.zzaqk();
    }
}
