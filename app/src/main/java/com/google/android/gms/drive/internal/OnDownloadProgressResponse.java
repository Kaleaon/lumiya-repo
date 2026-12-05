package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveFileRange;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OnDownloadProgressResponse extends AbstractSafeParcelable {
    final long KN;
    final long KO;
    final List<DriveFileRange> KP;
    final int mVersionCode;
    final int zzbqm;
    private static final List<DriveFileRange> KM = Collections.emptyList();
    public static final Parcelable.Creator<OnDownloadProgressResponse> CREATOR = new zzav();

    OnDownloadProgressResponse(int i, long j, long j2, int i2, List<DriveFileRange> list) {
        this.mVersionCode = i;
        this.KN = j;
        this.KO = j2;
        this.zzbqm = i2;
        this.KP = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzav.zza(this, parcel, i);
    }

    public long zzbcm() {
        return this.KN;
    }

    public long zzbcn() {
        return this.KO;
    }
}
