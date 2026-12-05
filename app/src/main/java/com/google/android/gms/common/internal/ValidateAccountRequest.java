package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ValidateAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ValidateAccountRequest> CREATOR = new zzak();
    final IBinder AW;
    private final Scope[] AX;
    private final int De;
    private final Bundle Df;
    private final String Dg;
    final int mVersionCode;

    ValidateAccountRequest(int i, int i2, IBinder iBinder, Scope[] scopeArr, Bundle bundle, String str) {
        this.mVersionCode = i;
        this.De = i2;
        this.AW = iBinder;
        this.AX = scopeArr;
        this.Df = bundle;
        this.Dg = str;
    }

    public String getCallingPackage() {
        return this.Dg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzak.zza(this, parcel, i);
    }

    public Scope[] zzavj() {
        return this.AX;
    }

    public int zzavl() {
        return this.De;
    }

    public Bundle zzavm() {
        return this.Df;
    }
}
