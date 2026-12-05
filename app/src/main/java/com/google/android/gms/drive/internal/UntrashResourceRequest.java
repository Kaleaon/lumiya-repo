package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class UntrashResourceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UntrashResourceRequest> CREATOR = new zzbw();
    final DriveId IT;
    final int mVersionCode;

    UntrashResourceRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    public UntrashResourceRequest(DriveId driveId) {
        this(1, driveId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbw.zza(this, parcel, i);
    }
}
