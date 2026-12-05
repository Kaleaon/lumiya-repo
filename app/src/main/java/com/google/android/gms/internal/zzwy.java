package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes3.dex */
public final class zzwy {
    public static final Api.zzf<com.google.android.gms.signin.internal.zzg> fa = new Api.zzf<>();
    public static final Api.zzf<com.google.android.gms.signin.internal.zzg> azY = new Api.zzf<>();
    public static final Api.zza<com.google.android.gms.signin.internal.zzg, zzxa> fb = new Api.zza<com.google.android.gms.signin.internal.zzg, zzxa>() { // from class: com.google.android.gms.internal.zzwy.1
        @Override // com.google.android.gms.common.api.Api.zza
        public com.google.android.gms.signin.internal.zzg zza(Context context, Looper looper, com.google.android.gms.common.internal.zzh zzhVar, zzxa zzxaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new com.google.android.gms.signin.internal.zzg(context, looper, true, zzhVar, zzxaVar == null ? zzxa.aAa : zzxaVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    static final Api.zza<com.google.android.gms.signin.internal.zzg, zza> azZ = new Api.zza<com.google.android.gms.signin.internal.zzg, zza>() { // from class: com.google.android.gms.internal.zzwy.2
        @Override // com.google.android.gms.common.api.Api.zza
        public com.google.android.gms.signin.internal.zzg zza(Context context, Looper looper, com.google.android.gms.common.internal.zzh zzhVar, zza zzaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new com.google.android.gms.signin.internal.zzg(context, looper, false, zzhVar, zzaVar.zzccz(), connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Scope hd = new Scope(Scopes.PROFILE);
    public static final Scope he = new Scope("email");
    public static final Api<zzxa> API = new Api<>("SignIn.API", fb, fa);
    public static final Api<zza> Hp = new Api<>("SignIn.INTERNAL_API", azZ, azY);

    public static class zza implements Api.ApiOptions.HasOptions {
        public Bundle zzccz() {
            return null;
        }
    }
}
