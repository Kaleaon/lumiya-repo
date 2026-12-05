package com.google.android.gms.drive.query;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.DriveSpace;
import com.google.android.gms.drive.query.internal.LogicalFilter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class zza implements Parcelable.Creator<Query> {
    static void zza(Query query, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 1, (Parcelable) query.MG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, query.MH, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, (Parcelable) query.MI, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, 5, query.MJ, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 6, query.MK);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 7, query.Ik, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 8, query.Kw);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1000, query.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzhi, reason: merged with bridge method [inline-methods] */
    public Query createFromParcel(Parcel parcel) {
        boolean zZzc = false;
        ArrayList arrayListZzc = null;
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        boolean zZzc2 = false;
        ArrayList<String> arrayListZzae = null;
        SortOrder sortOrder = null;
        String strZzq = null;
        LogicalFilter logicalFilter = null;
        int iZzg = 0;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    logicalFilter = (LogicalFilter) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, LogicalFilter.CREATOR);
                    break;
                case 3:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    break;
                case 4:
                    sortOrder = (SortOrder) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, SortOrder.CREATOR);
                    break;
                case 5:
                    arrayListZzae = com.google.android.gms.common.internal.safeparcel.zza.zzae(parcel, iZzcp);
                    break;
                case 6:
                    zZzc2 = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcp);
                    break;
                case 7:
                    arrayListZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcp, DriveSpace.CREATOR);
                    break;
                case 8:
                    zZzc = com.google.android.gms.common.internal.safeparcel.zza.zzc(parcel, iZzcp);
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
        return new Query(iZzg, logicalFilter, strZzq, sortOrder, arrayListZzae, zZzc2, arrayListZzc, zZzc);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzmj, reason: merged with bridge method [inline-methods] */
    public Query[] newArray(int i) {
        return new Query[i];
    }
}
