package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class DriveFileRange extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DriveFileRange> CREATOR = new zzc();
    final long Hs;
    final long Ht;
    final int mVersionCode;

    DriveFileRange(int i, long j, long j2) {
        this.mVersionCode = i;
        this.Hs = j;
        this.Ht = j2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
