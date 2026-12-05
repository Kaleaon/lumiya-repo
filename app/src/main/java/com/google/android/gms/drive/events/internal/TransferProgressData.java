package com.google.android.gms.drive.events.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class TransferProgressData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TransferProgressData> CREATOR = new zzc();
    final DriveId Hi;
    final int IC;
    final long IG;
    final long IH;
    final int mVersionCode;
    final int zzbqm;

    TransferProgressData(int i, int i2, DriveId driveId, int i3, long j, long j2) {
        this.mVersionCode = i;
        this.IC = i2;
        this.Hi = driveId;
        this.zzbqm = i3;
        this.IG = j;
        this.IH = j2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        TransferProgressData transferProgressData = (TransferProgressData) obj;
        return this.IC == transferProgressData.IC && zzab.equal(this.Hi, transferProgressData.Hi) && this.zzbqm == transferProgressData.zzbqm && this.IG == transferProgressData.IG && this.IH == transferProgressData.IH;
    }

    public long getBytesTransferred() {
        return this.IG;
    }

    public DriveId getDriveId() {
        return this.Hi;
    }

    public int getStatus() {
        return this.zzbqm;
    }

    public long getTotalBytes() {
        return this.IH;
    }

    public int hashCode() {
        return zzab.hashCode(Integer.valueOf(this.IC), this.Hi, Integer.valueOf(this.zzbqm), Long.valueOf(this.IG), Long.valueOf(this.IH));
    }

    public String toString() {
        return String.format("TransferProgressData[TransferType: %d, DriveId: %s, status: %d, bytes transferred: %d, total bytes: %d]", Integer.valueOf(this.IC), this.Hi, Integer.valueOf(this.zzbqm), Long.valueOf(this.IG), Long.valueOf(this.IH));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }

    public int zzbca() {
        return this.IC;
    }
}
