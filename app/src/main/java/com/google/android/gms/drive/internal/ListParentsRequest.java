package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class ListParentsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ListParentsRequest> CREATOR = new zzaq();
    final DriveId KA;
    final int mVersionCode;

    ListParentsRequest(int i, DriveId driveId) {
        this.mVersionCode = i;
        this.KA = driveId;
    }

    public ListParentsRequest(DriveId driveId) {
        this(1, driveId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaq.zza(this, parcel, i);
    }
}
