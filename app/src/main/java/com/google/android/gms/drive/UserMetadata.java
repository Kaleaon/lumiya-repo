package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class UserMetadata extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserMetadata> CREATOR = new zzl();
    final String Ib;
    final String Ic;
    final boolean Id;
    final String Ie;
    final String gV;
    final int mVersionCode;

    UserMetadata(int i, String str, String str2, String str3, boolean z, String str4) {
        this.mVersionCode = i;
        this.Ib = str;
        this.gV = str2;
        this.Ic = str3;
        this.Id = z;
        this.Ie = str4;
    }

    public UserMetadata(String str, String str2, String str3, boolean z, String str4) {
        this(1, str, str2, str3, z, str4);
    }

    public String toString() {
        return String.format("Permission ID: '%s', Display Name: '%s', Picture URL: '%s', Authenticated User: %b, Email: '%s'", this.Ib, this.gV, this.Ic, Boolean.valueOf(this.Id), this.Ie);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }
}
