package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.ChangeSequenceNumber;
import com.google.android.gms.drive.DriveSpace;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class GetChangesRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetChangesRequest> CREATOR = new zzah();
    final List<DriveSpace> Ik;
    private final Set<DriveSpace> Il;
    final ChangeSequenceNumber Ku;
    final int Kv;
    final boolean Kw;
    final int mVersionCode;

    private GetChangesRequest(int i, ChangeSequenceNumber changeSequenceNumber, int i2, List<DriveSpace> list, Set<DriveSpace> set, boolean z) {
        this.mVersionCode = i;
        this.Ku = changeSequenceNumber;
        this.Kv = i2;
        this.Ik = list;
        this.Il = set;
        this.Kw = z;
    }

    GetChangesRequest(int i, ChangeSequenceNumber changeSequenceNumber, int i2, List<DriveSpace> list, boolean z) {
        this(i, changeSequenceNumber, i2, list, list == null ? null : new HashSet(list), z);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzah.zza(this, parcel, i);
    }
}
