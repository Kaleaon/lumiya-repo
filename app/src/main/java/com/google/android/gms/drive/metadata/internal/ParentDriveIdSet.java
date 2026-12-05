package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class ParentDriveIdSet extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ParentDriveIdSet> CREATOR = new zzl();
    final List<PartialDriveId> LD;
    final int mVersionCode;

    public ParentDriveIdSet() {
        this(1, new ArrayList());
    }

    ParentDriveIdSet(int i, List<PartialDriveId> list) {
        this.mVersionCode = i;
        this.LD = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzl.zza(this, parcel, i);
    }

    public void zza(PartialDriveId partialDriveId) {
        this.LD.add(partialDriveId);
    }

    public Set<DriveId> zzak(long j) {
        HashSet hashSet = new HashSet();
        Iterator<PartialDriveId> it = this.LD.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().zzal(j));
        }
        return hashSet;
    }
}
