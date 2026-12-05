package com.google.android.gms.internal;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
public class zzqf implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    public final Api<?> tv;
    private final int wT;
    private zzqg wU;

    public zzqf(Api<?> api, int i) {
        this.tv = api;
        this.wT = i;
    }

    private void zzaqx() {
        com.google.android.gms.common.internal.zzac.zzb(this.wU, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnected(@Nullable Bundle bundle) {
        zzaqx();
        this.wU.onConnected(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        zzaqx();
        this.wU.zza(connectionResult, this.tv, this.wT);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
    public void onConnectionSuspended(int i) {
        zzaqx();
        this.wU.onConnectionSuspended(i);
    }

    public void zza(zzqg zzqgVar) {
        this.wU = zzqgVar;
    }
}
