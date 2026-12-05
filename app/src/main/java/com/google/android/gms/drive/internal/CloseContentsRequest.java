package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes3.dex */
public class CloseContentsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloseContentsRequest> CREATOR = new zzi();
    final Contents IV;
    final int IX;
    final Boolean IZ;
    final int mVersionCode;

    CloseContentsRequest(int i, Contents contents, Boolean bool, int i2) {
        this.mVersionCode = i;
        this.IV = contents;
        this.IZ = bool;
        this.IX = i2;
    }

    public CloseContentsRequest(int i, boolean z) {
        this(1, null, Boolean.valueOf(z), i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
