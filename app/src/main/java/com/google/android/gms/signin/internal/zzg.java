package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.internal.zzk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzl;
import com.google.android.gms.common.internal.zzr;
import com.google.android.gms.internal.zzwz;
import com.google.android.gms.internal.zzxa;

/* JADX INFO: loaded from: classes3.dex */
public class zzg extends zzl<zze> implements zzwz {
    private Integer Ca;
    private final boolean aAk;
    private final Bundle aAl;
    private final com.google.android.gms.common.internal.zzh xB;

    public zzg(Context context, Looper looper, boolean z, com.google.android.gms.common.internal.zzh zzhVar, Bundle bundle, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 44, zzhVar, connectionCallbacks, onConnectionFailedListener);
        this.aAk = z;
        this.xB = zzhVar;
        this.aAl = bundle;
        this.Ca = zzhVar.zzaun();
    }

    public zzg(Context context, Looper looper, boolean z, com.google.android.gms.common.internal.zzh zzhVar, zzxa zzxaVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this(context, looper, z, zzhVar, zza(zzhVar), connectionCallbacks, onConnectionFailedListener);
    }

    public static Bundle zza(com.google.android.gms.common.internal.zzh zzhVar) {
        zzxa zzxaVarZzaum = zzhVar.zzaum();
        Integer numZzaun = zzhVar.zzaun();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", zzhVar.getAccount());
        if (numZzaun != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numZzaun.intValue());
        }
        if (zzxaVarZzaum != null) {
            bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", zzxaVarZzaum.zzcdb());
            bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", zzxaVarZzaum.zzahk());
            bundle.putString("com.google.android.gms.signin.internal.serverClientId", zzxaVarZzaum.zzahn());
            bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
            bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", zzxaVarZzaum.zzahm());
            bundle.putString("com.google.android.gms.signin.internal.hostedDomain", zzxaVarZzaum.zzaho());
            bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", zzxaVarZzaum.zzcdc());
            if (zzxaVarZzaum.zzcdd() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.authApiSignInModuleVersion", zzxaVarZzaum.zzcdd().longValue());
            }
            if (zzxaVarZzaum.zzcde() != null) {
                bundle.putLong("com.google.android.gms.signin.internal.realClientLibraryVersion", zzxaVarZzaum.zzcde().longValue());
            }
        }
        return bundle;
    }

    private ResolveAccountRequest zzcdj() {
        Account accountZzatv = this.xB.zzatv();
        return new ResolveAccountRequest(accountZzatv, this.Ca.intValue(), "<<default account>>".equals(accountZzatv.name) ? zzk.zzbd(getContext()).zzaic() : null);
    }

    @Override // com.google.android.gms.internal.zzwz
    public void connect() {
        zza(new com.google.android.gms.common.internal.zze.zzi());
    }

    @Override // com.google.android.gms.internal.zzwz
    public void zza(zzr zzrVar, boolean z) {
        try {
            ((zze) zzatx()).zza(zzrVar, this.Ca.intValue(), z);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
        }
    }

    @Override // com.google.android.gms.internal.zzwz
    public void zza(zzd zzdVar) {
        zzac.zzb(zzdVar, "Expecting a valid ISignInCallbacks");
        try {
            ((zze) zzatx()).zza(new SignInRequest(zzcdj()), zzdVar);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                zzdVar.zzb(new SignInResponse(8));
            } catch (RemoteException e2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.zze
    protected Bundle zzagl() {
        if (!getContext().getPackageName().equals(this.xB.zzauj())) {
            this.aAl.putString("com.google.android.gms.signin.internal.realClientPackageName", this.xB.zzauj());
        }
        return this.aAl;
    }

    @Override // com.google.android.gms.common.internal.zze, com.google.android.gms.common.api.Api.zze
    public boolean zzahd() {
        return this.aAk;
    }

    @Override // com.google.android.gms.internal.zzwz
    public void zzcda() {
        try {
            ((zze) zzatx()).zzaaf(this.Ca.intValue());
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
        }
    }

    @Override // com.google.android.gms.common.internal.zze
    protected String zzix() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.zze
    protected String zziy() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zze
    /* JADX INFO: renamed from: zzlc, reason: merged with bridge method [inline-methods] */
    public zze zzh(IBinder iBinder) {
        return zze.zza.zzlb(iBinder);
    }
}
