package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RealtimeDocumentSyncRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RealtimeDocumentSyncRequest> CREATOR = new zzk();
    final List<String> HZ;
    final List<String> Ia;
    final int mVersionCode;

    RealtimeDocumentSyncRequest(int i, List<String> list, List<String> list2) {
        this.mVersionCode = i;
        this.HZ = (List) zzac.zzy(list);
        this.Ia = (List) zzac.zzy(list2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }
}
