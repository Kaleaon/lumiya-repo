package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class OnDriveIdResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnDriveIdResponse> CREATOR = new zzaw();
    DriveId IT;
    final int mVersionCode;

    OnDriveIdResponse(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    public DriveId getDriveId() {
        return this.IT;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaw.zza(this, parcel, i);
    }
}
