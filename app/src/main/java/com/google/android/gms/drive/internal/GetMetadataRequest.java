package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class GetMetadataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetMetadataRequest> CREATOR = new zzaj();
    final DriveId IT;
    final boolean Ky;
    final int mVersionCode;

    GetMetadataRequest(int i, DriveId driveId, boolean z) {
        this.mVersionCode = i;
        this.IT = driveId;
        this.Ky = z;
    }

    public GetMetadataRequest(DriveId driveId, boolean z) {
        this(1, driveId, z);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaj.zza(this, parcel, i);
    }
}
