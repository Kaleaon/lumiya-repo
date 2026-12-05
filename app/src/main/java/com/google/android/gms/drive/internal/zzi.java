package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.Contents;

/* JADX INFO: loaded from: classes3.dex */
public class zzi implements Parcelable.Creator<CloseContentsRequest> {
    static void zza(CloseContentsRequest closeContentsRequest, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, closeContentsRequest.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) closeContentsRequest.IV, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, closeContentsRequest.IZ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 4, closeContentsRequest.IX);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzff, reason: merged with bridge method [inline-methods] */
    public CloseContentsRequest createFromParcel(Parcel parcel) {
        int iZzg;
        Boolean boolZzd;
        Contents contents;
        int iZzg2;
        Boolean bool = null;
        int i = 0;
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        Contents contents2 = null;
        int i2 = 0;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    int i3 = i;
                    boolZzd = bool;
                    contents = contents2;
                    iZzg2 = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    iZzg = i3;
                    break;
                case 2:
                    iZzg2 = i2;
                    Boolean bool2 = bool;
                    contents = (Contents) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, Contents.CREATOR);
                    iZzg = i;
                    boolZzd = bool2;
                    break;
                case 3:
                    contents = contents2;
                    iZzg2 = i2;
                    int i4 = i;
                    boolZzd = com.google.android.gms.common.internal.safeparcel.zza.zzd(parcel, iZzcp);
                    iZzg = i4;
                    break;
                case 4:
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    boolZzd = bool;
                    contents = contents2;
                    iZzg2 = i2;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    iZzg = i;
                    boolZzd = bool;
                    contents = contents2;
                    iZzg2 = i2;
                    break;
            }
            i2 = iZzg2;
            contents2 = contents;
            bool = boolZzd;
            i = iZzg;
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new CloseContentsRequest(i2, contents2, bool, i);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzkb, reason: merged with bridge method [inline-methods] */
    public CloseContentsRequest[] newArray(int i) {
        return new CloseContentsRequest[i];
    }
}
