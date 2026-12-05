package com.google.android.gms.drive.events.internal;

import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.zzj;

/* JADX INFO: loaded from: classes3.dex */
public class zzb implements zzj {
    private final DriveId Hi;
    private final int IC;
    private final int zzbqm;

    public zzb(TransferProgressData transferProgressData) {
        this.Hi = transferProgressData.getDriveId();
        this.IC = transferProgressData.zzbca();
        this.zzbqm = transferProgressData.getStatus();
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        zzb zzbVar = (zzb) obj;
        return zzab.equal(this.Hi, zzbVar.Hi) && this.IC == zzbVar.IC && this.zzbqm == zzbVar.zzbqm;
    }

    public int hashCode() {
        return zzab.hashCode(this.Hi, Integer.valueOf(this.IC), Integer.valueOf(this.zzbqm));
    }

    public String toString() {
        return String.format("FileTransferState[TransferType: %d, DriveId: %s, status: %d]", Integer.valueOf(this.IC), this.Hi, Integer.valueOf(this.zzbqm));
    }
}
