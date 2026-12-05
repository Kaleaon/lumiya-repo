package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class ControlProgressRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ControlProgressRequest> CREATOR = new zzj();
    final DriveId Hi;
    final int Ja;
    final int Jb;
    final ParcelableTransferPreferences Jc;
    final int mVersionCode;

    ControlProgressRequest(int i, int i2, int i3, DriveId driveId, ParcelableTransferPreferences parcelableTransferPreferences) {
        this.mVersionCode = i;
        this.Ja = i2;
        this.Jb = i3;
        this.Hi = driveId;
        this.Jc = parcelableTransferPreferences;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }
}
