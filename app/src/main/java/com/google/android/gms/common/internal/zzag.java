package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class zzag extends com.google.android.gms.dynamic.zzg<zzy> {
    private static final zzag Da = new zzag();

    private zzag() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View zzb(Context context, int i, int i2) throws com.google.android.gms.dynamic.zzg.zza {
        return Da.zzc(context, i, i2);
    }

    private View zzc(Context context, int i, int i2) throws com.google.android.gms.dynamic.zzg.zza {
        try {
            SignInButtonConfig signInButtonConfig = new SignInButtonConfig(i, i2, null);
            return (View) com.google.android.gms.dynamic.zze.zzae(zzcu(context).zza(com.google.android.gms.dynamic.zze.zzac(context), signInButtonConfig));
        } catch (Exception e) {
            throw new com.google.android.gms.dynamic.zzg.zza(new StringBuilder(64).append("Could not get button with size ").append(i).append(" and color ").append(i2).toString(), e);
        }
    }

    @Override // com.google.android.gms.dynamic.zzg
    /* JADX INFO: renamed from: zzdz, reason: merged with bridge method [inline-methods] */
    public zzy zzc(IBinder iBinder) {
        return zzy.zza.zzdy(iBinder);
    }
}
