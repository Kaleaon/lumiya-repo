package com.google.android.gms.drive.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public class zzbf implements Parcelable.Creator<OnStartStreamSession> {
    static void zza(OnStartStreamSession onStartStreamSession, Parcel parcel, int i) {
        int iZzcr = com.google.android.gms.common.internal.safeparcel.zzb.zzcr(parcel);
        com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, 1, onStartStreamSession.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 2, (Parcelable) onStartStreamSession.La, i, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 3, onStartStreamSession.Lb, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, 4, onStartStreamSession.zzaue, false);
        com.google.android.gms.common.internal.safeparcel.zzb.zzaj(parcel, iZzcr);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzgk, reason: merged with bridge method [inline-methods] */
    public OnStartStreamSession createFromParcel(Parcel parcel) {
        String strZzq;
        IBinder iBinderZzr;
        ParcelFileDescriptor parcelFileDescriptor;
        int iZzg;
        String str = null;
        int iZzcq = com.google.android.gms.common.internal.safeparcel.zza.zzcq(parcel);
        int i = 0;
        IBinder iBinder = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        while (parcel.dataPosition() < iZzcq) {
            int iZzcp = com.google.android.gms.common.internal.safeparcel.zza.zzcp(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zza.zzgv(iZzcp)) {
                case 1:
                    String str2 = str;
                    iBinderZzr = iBinder;
                    parcelFileDescriptor = parcelFileDescriptor2;
                    iZzg = com.google.android.gms.common.internal.safeparcel.zza.zzg(parcel, iZzcp);
                    strZzq = str2;
                    break;
                case 2:
                    iZzg = i;
                    IBinder iBinder2 = iBinder;
                    parcelFileDescriptor = (ParcelFileDescriptor) com.google.android.gms.common.internal.safeparcel.zza.zza(parcel, iZzcp, ParcelFileDescriptor.CREATOR);
                    strZzq = str;
                    iBinderZzr = iBinder2;
                    break;
                case 3:
                    parcelFileDescriptor = parcelFileDescriptor2;
                    iZzg = i;
                    String str3 = str;
                    iBinderZzr = com.google.android.gms.common.internal.safeparcel.zza.zzr(parcel, iZzcp);
                    strZzq = str3;
                    break;
                case 4:
                    strZzq = com.google.android.gms.common.internal.safeparcel.zza.zzq(parcel, iZzcp);
                    iBinderZzr = iBinder;
                    parcelFileDescriptor = parcelFileDescriptor2;
                    iZzg = i;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zza.zzb(parcel, iZzcp);
                    strZzq = str;
                    iBinderZzr = iBinder;
                    parcelFileDescriptor = parcelFileDescriptor2;
                    iZzg = i;
                    break;
            }
            i = iZzg;
            parcelFileDescriptor2 = parcelFileDescriptor;
            iBinder = iBinderZzr;
            str = strZzq;
        }
        if (parcel.dataPosition() != iZzcq) {
            throw new com.google.android.gms.common.internal.safeparcel.zza.C0004zza(new StringBuilder(37).append("Overread allowed size end=").append(iZzcq).toString(), parcel);
        }
        return new OnStartStreamSession(i, parcelFileDescriptor2, iBinder, str);
    }

    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: zzll, reason: merged with bridge method [inline-methods] */
    public OnStartStreamSession[] newArray(int i) {
        return new OnStartStreamSession[i];
    }
}
