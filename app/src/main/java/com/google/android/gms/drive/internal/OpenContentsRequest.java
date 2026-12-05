package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class OpenContentsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OpenContentsRequest> CREATOR = new zzbh();
    final int Hh;
    final DriveId IT;
    final int Lc;
    final int mVersionCode;

    OpenContentsRequest(int i, DriveId driveId, int i2, int i3) {
        this.mVersionCode = i;
        this.IT = driveId;
        this.Hh = i2;
        this.Lc = i3;
    }

    public OpenContentsRequest(DriveId driveId, int i, int i2) {
        this(1, driveId, i, i2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbh.zza(this, parcel, i);
    }
}
