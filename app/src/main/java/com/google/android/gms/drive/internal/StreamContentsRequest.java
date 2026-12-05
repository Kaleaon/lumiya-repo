package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class StreamContentsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreamContentsRequest> CREATOR = new zzbs();
    final DriveId IT;
    final int mVersionCode;

    StreamContentsRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbs.zza(this, parcel, i);
    }
}
