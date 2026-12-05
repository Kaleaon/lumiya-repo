package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class RemovePermissionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemovePermissionRequest> CREATOR = new zzbn();
    final String HE;
    final String HT;
    final DriveId Hi;
    final boolean IN;
    final int mVersionCode;

    RemovePermissionRequest(int i, DriveId driveId, String str, boolean z, String str2) {
        this.mVersionCode = i;
        this.Hi = driveId;
        this.HT = str;
        this.IN = z;
        this.HE = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbn.zza(this, parcel, i);
    }
}
