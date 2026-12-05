package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.ChangeSequenceNumber;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.WriteAwareParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OnChangesResponse extends WriteAwareParcelable {
    public static final Parcelable.Creator<OnChangesResponse> CREATOR = new zzas();
    final DataHolder KG;
    final List<DriveId> KH;
    final ChangeSequenceNumber KI;
    final boolean KJ;
    final int mVersionCode;

    OnChangesResponse(int i, DataHolder dataHolder, List<DriveId> list, ChangeSequenceNumber changeSequenceNumber, boolean z) {
        this.mVersionCode = i;
        this.KG = dataHolder;
        this.KH = list;
        this.KI = changeSequenceNumber;
        this.KJ = z;
    }

    @Override // com.google.android.gms.drive.WriteAwareParcelable
    protected void zzak(Parcel parcel, int i) {
        zzas.zza(this, parcel, i | 1);
    }
}
