package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class BeginCompoundOperationRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<BeginCompoundOperationRequest> CREATOR = new zza();
    final boolean Nr;
    final boolean Ns;
    final String mName;
    final int mVersionCode;

    BeginCompoundOperationRequest(int i, boolean z, String str, boolean z2) {
        this.mVersionCode = i;
        this.Nr = z;
        this.mName = str;
        this.Ns = z2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
