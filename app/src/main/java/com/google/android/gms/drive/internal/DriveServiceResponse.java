package com.google.android.gms.drive.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DriveServiceResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DriveServiceResponse> CREATOR = new zzad();
    final IBinder Km;
    final int mVersionCode;

    DriveServiceResponse(int i, IBinder iBinder) {
        this.mVersionCode = i;
        this.Km = iBinder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzad.zza(this, parcel, i);
    }

    public com.google.android.gms.common.internal.zzs zzbci() {
        return com.google.android.gms.common.internal.zzs.zza.zzds(this.Km);
    }
}
