package com.google.android.gms.drive.realtime.internal.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ValueChangedDetails extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ValueChangedDetails> CREATOR = new zzh();
    final int Nz;
    final int mVersionCode;

    ValueChangedDetails(int i, int i2) {
        this.mVersionCode = i;
        this.Nz = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
