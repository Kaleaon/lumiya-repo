package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CancelPendingActionsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CancelPendingActionsRequest> CREATOR = new zze();
    final List<String> Ip;
    final int mVersionCode;

    CancelPendingActionsRequest(int i, List<String> list) {
        this.mVersionCode = i;
        this.Ip = list;
    }

    public CancelPendingActionsRequest(List<String> list) {
        this(1, list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
