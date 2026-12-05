package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes3.dex */
public class CloseContentsAndUpdateMetadataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CloseContentsAndUpdateMetadataRequest> CREATOR = new zzh();
    final String HE;
    final boolean HF;
    final boolean HJ;
    final DriveId IT;
    final MetadataBundle IU;
    final Contents IV;
    final int IW;
    final int IX;
    final boolean IY;
    final int mVersionCode;

    CloseContentsAndUpdateMetadataRequest(int i, DriveId driveId, MetadataBundle metadataBundle, Contents contents, boolean z, String str, int i2, int i3, boolean z2, boolean z3) {
        this.mVersionCode = i;
        this.IT = driveId;
        this.IU = metadataBundle;
        this.IV = contents;
        this.HF = z;
        this.HE = str;
        this.IW = i2;
        this.IX = i3;
        this.IY = z2;
        this.HJ = z3;
    }

    public CloseContentsAndUpdateMetadataRequest(DriveId driveId, MetadataBundle metadataBundle, int i, boolean z, com.google.android.gms.drive.zzi zziVar) {
        this(1, driveId, metadataBundle, null, zziVar.zzbbb(), zziVar.zzbba(), zziVar.zzbbc(), i, z, zziVar.zzbbh());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
