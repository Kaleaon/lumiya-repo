package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.WriteAwareParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class OnListEntriesResponse extends WriteAwareParcelable {
    public static final Parcelable.Creator<OnListEntriesResponse> CREATOR = new zzaz();
    final boolean Jt;
    final DataHolder KX;
    final int mVersionCode;

    OnListEntriesResponse(int i, DataHolder dataHolder, boolean z) {
        this.mVersionCode = i;
        this.KX = dataHolder;
        this.Jt = z;
    }

    @Override // com.google.android.gms.drive.WriteAwareParcelable
    protected void zzak(Parcel parcel, int i) {
        zzaz.zza(this, parcel, i);
    }

    public DataHolder zzbcp() {
        return this.KX;
    }

    public boolean zzbcq() {
        return this.Jt;
    }
}
