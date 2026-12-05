package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class TrashResourceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TrashResourceRequest> CREATOR = new zzbu();
    final DriveId IT;
    final int mVersionCode;

    TrashResourceRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    public TrashResourceRequest(DriveId driveId) {
        this(1, driveId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbu.zza(this, parcel, i);
    }
}
