package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteResourceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeleteResourceRequest> CREATOR = new zzq();
    final DriveId IT;
    final int mVersionCode;

    DeleteResourceRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    public DeleteResourceRequest(DriveId driveId) {
        this(1, driveId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzq.zza(this, parcel, i);
    }
}
