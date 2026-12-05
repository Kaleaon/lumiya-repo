package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class CreateContentsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CreateContentsRequest> CREATOR = new zzk();
    final int Hh;
    final int mVersionCode;

    public CreateContentsRequest(int i) {
        this(1, i);
    }

    CreateContentsRequest(int i, int i2) {
        this.mVersionCode = i;
        com.google.android.gms.common.internal.zzac.zzb(i2 == 536870912 || i2 == 805306368, "Cannot create a new read-only contents!");
        this.Hh = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }
}
