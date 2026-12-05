package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.events.internal.TransferProgressData;

/* JADX INFO: loaded from: classes3.dex */
public class zzn implements Parcelable.Creator<TransferProgressEvent> {
    static void zza(TransferProgressEvent transferProgressEvent, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, transferProgressEvent.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) transferProgressEvent.IB, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzet, reason: merged with bridge method [inline-methods] */
    public TransferProgressEvent createFromParcel(Parcel parcel) {
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        int iZzg = 0;
        TransferProgressData transferProgressData = null;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    break;
                case 2:
                    transferProgressData = (TransferProgressData) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, TransferProgressData.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new TransferProgressEvent(iZzg, transferProgressData);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzjp, reason: merged with bridge method [inline-methods] */
    public TransferProgressEvent[] newArray(int i) {
        return new TransferProgressEvent[i];
    }
}
