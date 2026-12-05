package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Permission;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GetPermissionsResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetPermissionsResponse> CREATOR = new zzal();
    final List<Permission> Kz;
    final int mVersionCode;
    final int zzbnh;

    GetPermissionsResponse(int i, List<Permission> list, int i2) {
        this.mVersionCode = i;
        this.Kz = list;
        this.zzbnh = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzal.zza(this, parcel, i);
    }
}
