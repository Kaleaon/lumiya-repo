package com.google.android.gms.drive.realtime.internal.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ReferenceShiftedDetails extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ReferenceShiftedDetails> CREATOR = new zze();
    final String NU;
    final String NV;
    final int NW;
    final int NX;
    final int mVersionCode;

    ReferenceShiftedDetails(int i, String str, String str2, int i2, int i3) {
        this.mVersionCode = i;
        this.NU = str;
        this.NV = str2;
        this.NW = i2;
        this.NX = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
