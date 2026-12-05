package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class UpdatePermissionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<UpdatePermissionRequest> CREATOR = new zzby();
    final String HE;
    final String HT;
    final DriveId Hi;
    final boolean IN;
    final int Lj;
    final int mVersionCode;

    UpdatePermissionRequest(int i, DriveId driveId, String str, int i2, boolean z, String str2) {
        this.mVersionCode = i;
        this.Hi = driveId;
        this.HT = str;
        this.Lj = i2;
        this.IN = z;
        this.HE = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzby.zza(this, parcel, i);
    }
}
