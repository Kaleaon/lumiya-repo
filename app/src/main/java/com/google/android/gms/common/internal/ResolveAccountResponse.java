package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ResolveAccountResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new zzae();
    IBinder AW;
    private boolean CX;
    final int mVersionCode;
    private ConnectionResult vm;
    private boolean xz;

    ResolveAccountResponse(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.AW = iBinder;
        this.vm = connectionResult;
        this.xz = z;
        this.CX = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolveAccountResponse)) {
            return false;
        }
        ResolveAccountResponse resolveAccountResponse = (ResolveAccountResponse) obj;
        return this.vm.equals(resolveAccountResponse.vm) && zzavd().equals(resolveAccountResponse.zzavd());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzae.zza(this, parcel, i);
    }

    public zzr zzavd() {
        return zzr.zza.zzdr(this.AW);
    }

    public ConnectionResult zzave() {
        return this.vm;
    }

    public boolean zzavf() {
        return this.xz;
    }

    public boolean zzavg() {
        return this.CX;
    }
}
