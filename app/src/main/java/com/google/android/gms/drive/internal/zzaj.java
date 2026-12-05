package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveId;

/* JADX INFO: loaded from: classes3.dex */
public class zzaj implements Parcelable.Creator<GetMetadataRequest> {
    static void zza(GetMetadataRequest getMetadataRequest, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, getMetadataRequest.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) getMetadataRequest.IT, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, getMetadataRequest.Ky);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzfs, reason: merged with bridge method [inline-methods] */
    public GetMetadataRequest createFromParcel(Parcel parcel) {
        boolean zZzc;
        DriveId driveId;
        int iZzg;
        boolean z = false;
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        DriveId driveId2 = null;
        int i = 0;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    boolean z2 = z;
                    driveId = driveId2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    zZzc = z2;
                    break;
                case 2:
                    DriveId driveId3 = (DriveId) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, DriveId.CREATOR);
                    iZzg = i;
                    zZzc = z;
                    driveId = driveId3;
                    break;
                case 3:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcp);
                    driveId = driveId2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    zZzc = z;
                    driveId = driveId2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            driveId2 = driveId;
            z = zZzc;
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new GetMetadataRequest(i, driveId2, z);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkt, reason: merged with bridge method [inline-methods] */
    public GetMetadataRequest[] newArray(int i) {
        return new GetMetadataRequest[i];
    }
}
