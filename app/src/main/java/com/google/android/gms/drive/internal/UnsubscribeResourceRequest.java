package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class UnsubscribeResourceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UnsubscribeResourceRequest> CREATOR = new zzbv();
    final DriveId IT;
    final int mVersionCode;

    UnsubscribeResourceRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.IT = driveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbv.zza(this, parcel, i);
    }
}
