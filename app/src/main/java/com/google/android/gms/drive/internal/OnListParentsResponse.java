package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.WriteAwareParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class OnListParentsResponse extends WriteAwareParcelable {
    public static final Parcelable.Creator<OnListParentsResponse> CREATOR = new zzba();
    final DataHolder KY;
    final int mVersionCode;

    OnListParentsResponse(int i, DataHolder dataHolder) {
        this.mVersionCode = i;
        this.KY = dataHolder;
    }

    @Override // com.google.android.gms.drive.WriteAwareParcelable
    protected void zzak(Parcel parcel, int i) {
        zzba.zza(this, parcel, i);
    }

    public DataHolder zzbcr() {
        return this.KY;
    }
}
