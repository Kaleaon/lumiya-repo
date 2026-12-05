package com.google.android.gms.drive.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class OnStartStreamSession extends AbstractSafeParcelable {
    public static final Parcelable.Creator<OnStartStreamSession> CREATOR = new zzbf();
    final ParcelFileDescriptor La;
    final IBinder Lb;
    final int mVersionCode;
    final String zzaue;

    OnStartStreamSession(int i, ParcelFileDescriptor parcelFileDescriptor, IBinder iBinder, String str) {
        this.mVersionCode = i;
        this.La = parcelFileDescriptor;
        this.Lb = iBinder;
        this.zzaue = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbf.zza(this, parcel, i | 1);
    }
}
