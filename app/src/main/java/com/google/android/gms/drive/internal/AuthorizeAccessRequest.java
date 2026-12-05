package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class AuthorizeAccessRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthorizeAccessRequest> CREATOR = new zzc();
    final DriveId Hi;
    final long IO;
    final int mVersionCode;

    AuthorizeAccessRequest(int i, long j, DriveId driveId) {
        this.mVersionCode = i;
        this.IO = j;
        this.Hi = driveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
