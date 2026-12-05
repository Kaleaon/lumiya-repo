package com.google.android.gms.drive.realtime.internal.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.realtime.internal.ParcelableChangeInfo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ParcelableEventList extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ParcelableEventList> CREATOR = new zzd();
    final DataHolder NQ;
    final boolean NR;
    final List<String> NS;
    final ParcelableChangeInfo NT;
    final int mVersionCode;
    final List<ParcelableEvent> zzamv;

    ParcelableEventList(int i, List<ParcelableEvent> list, DataHolder dataHolder, boolean z, List<String> list2, ParcelableChangeInfo parcelableChangeInfo) {
        this.mVersionCode = i;
        this.zzamv = list;
        this.NQ = dataHolder;
        this.NR = z;
        this.NS = list2;
        this.NT = parcelableChangeInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
