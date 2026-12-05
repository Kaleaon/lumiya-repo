package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrx {
    public static final Api.zzf<zzsb> fa = new Api.zzf<>();
    private static final Api.zza<zzsb, Api.ApiOptions.NoOptions> fb = new Api.zza<zzsb, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzrx.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public zzsb zza(Context context, Looper looper, com.google.android.gms.common.internal.zzh zzhVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzsb(context, looper, zzhVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Common.API", fb, fa);
    public static final zzry Dh = new zzrz();
}
