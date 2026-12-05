package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class OnSyncMoreResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnSyncMoreResponse> CREATOR = new zzbg();
    final boolean Jt;
    final int mVersionCode;

    OnSyncMoreResponse(int i, boolean z) {
        this.mVersionCode = i;
        this.Jt = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbg.zza(this, parcel, i);
    }
}
