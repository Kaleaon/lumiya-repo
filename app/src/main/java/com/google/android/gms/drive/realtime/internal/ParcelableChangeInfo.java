package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.realtime.internal.event.ParcelableEvent;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ParcelableChangeInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ParcelableChangeInfo> CREATOR = new zzp();
    final int mVersionCode;
    final long tr;
    final List<ParcelableEvent> zzamv;

    ParcelableChangeInfo(int i, long j, List<ParcelableEvent> list) {
        this.mVersionCode = i;
        this.tr = j;
        this.zzamv = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
