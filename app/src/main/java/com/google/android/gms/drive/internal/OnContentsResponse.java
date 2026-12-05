package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes3.dex */
public class OnContentsResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnContentsResponse> CREATOR = new zzat();
    final Contents JL;
    final boolean KK;
    final int mVersionCode;

    OnContentsResponse(int i, Contents contents, boolean z) {
        this.mVersionCode = i;
        this.JL = contents;
        this.KK = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzat.zza(this, parcel, i);
    }

    public Contents zzbcj() {
        return this.JL;
    }

    public boolean zzbck() {
        return this.KK;
    }
}
