package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class zzm implements Parcelable.Creator<NotFilter> {
    static void zza(NotFilter notFilter, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) notFilter.Nh, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, notFilter.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzht, reason: merged with bridge method [inline-methods] */
    public NotFilter createFromParcel(Parcel parcel) {
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        int iZzg = 0;
        FilterHolder filterHolder = null;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    filterHolder = (FilterHolder) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, FilterHolder.CREATOR);
                    break;
                case 1000:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new NotFilter(iZzg, filterHolder);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmu, reason: merged with bridge method [inline-methods] */
    public NotFilter[] newArray(int i) {
        return new NotFilter[i];
    }
}
