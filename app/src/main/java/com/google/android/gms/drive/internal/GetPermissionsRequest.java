package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class GetPermissionsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetPermissionsRequest> CREATOR = new zzak();
    final DriveId Hi;
    final int mVersionCode;

    GetPermissionsRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.Hi = driveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzak.zza(this, parcel, i);
    }
}
