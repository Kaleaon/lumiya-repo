package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes3.dex */
public class OnMetadataResponse extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnMetadataResponse> CREATOR = new zzbb();
    final MetadataBundle Jg;
    final int mVersionCode;

    OnMetadataResponse(int i, MetadataBundle metadataBundle) {
        this.mVersionCode = i;
        this.Jg = metadataBundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbb.zza(this, parcel, i);
    }

    public MetadataBundle zzbcs() {
        return this.Jg;
    }
}
