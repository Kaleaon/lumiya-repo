package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class zzl implements Parcelable.Creator<UserMetadata> {
    static void zza(UserMetadata userMetadata, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, userMetadata.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, userMetadata.Ib, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, userMetadata.gV, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, userMetadata.Ic, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 5, userMetadata.Id);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, userMetadata.Ie, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzen, reason: merged with bridge method [inline-methods] */
    public UserMetadata createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        String strZzq = null;
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        String strZzq2 = null;
        String strZzq3 = null;
        String strZzq4 = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    break;
                case 2:
                    strZzq4 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    break;
                case 3:
                    strZzq3 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    break;
                case 4:
                    strZzq2 = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    break;
                case 5:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcp);
                    break;
                case 6:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new UserMetadata(iZzg, strZzq4, strZzq3, strZzq2, zZzc, strZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzji, reason: merged with bridge method [inline-methods] */
    public UserMetadata[] newArray(int i) {
        return new UserMetadata[i];
    }
}
