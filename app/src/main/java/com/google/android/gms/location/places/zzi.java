package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* JADX INFO: loaded from: classes3.dex */
public class zzi implements Parcelable.Creator<PlaceReport> {
    static void zza(PlaceReport placeReport, Parcel parcel, int i) {
        int iZzcr = zzb.zzcr(parcel);
        zzb.zzc(parcel, 1, placeReport.mVersionCode);
        zzb.zza(parcel, 2, placeReport.getPlaceId(), false);
        zzb.zza(parcel, 3, placeReport.getTag(), false);
        zzb.zza(parcel, 4, placeReport.getSource(), false);
        zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzny, reason: merged with bridge method [inline-methods] */
    public PlaceReport createFromParcel(Parcel parcel) {
        String strZzq = null;
        int iZzcq = zza.zzcq(parcel);
        int iZzg = 0;
        String strZzq2 = null;
        String strZzq3 = null;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = zza.zzcp(parcel);
            switch (zza.zzgv(iZzcp)) {
                case 1:
                    iZzg = zza.zzg(parcel, iZzcp);
                    break;
                case 2:
                    strZzq3 = zza.zzq(parcel, iZzcp);
                    break;
                case 3:
                    strZzq2 = zza.zzq(parcel, iZzcp);
                    break;
                case 4:
                    strZzq = zza.zzq(parcel, iZzcp);
                    break;
                default:
                    zza.zzb(parcel, iZzcp);
                    break;
            }
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new PlaceReport(iZzg, strZzq3, strZzq2, strZzq);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzvb, reason: merged with bridge method [inline-methods] */
    public PlaceReport[] newArray(int i) {
        return new PlaceReport[i];
    }
}
