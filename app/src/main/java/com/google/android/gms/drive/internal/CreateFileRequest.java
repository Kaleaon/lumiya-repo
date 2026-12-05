package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes3.dex */
public class CreateFileRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CreateFileRequest> CREATOR = new zzn();
    final String HE;
    final String HH;
    final boolean IN;
    final Contents IV;
    final MetadataBundle Jg;
    final Integer Jh;
    final DriveId Ji;
    final int Jj;
    final int Jk;
    final int mVersionCode;

    CreateFileRequest(int i, DriveId driveId, MetadataBundle metadataBundle, Contents contents, Integer num, boolean z, String str, int i2, int i3, String str2) {
        if (contents != null && i3 != 0) {
            com.google.android.gms.common.internal.zzac.zzb(contents.getRequestId() == i3, "inconsistent contents reference");
        }
        if ((num == null || num.intValue() == 0) && contents == null && i3 == 0) {
            throw new IllegalArgumentException("Need a valid contents");
        }
        this.mVersionCode = i;
        this.Ji = (DriveId) com.google.android.gms.common.internal.zzac.zzy(driveId);
        this.Jg = (MetadataBundle) com.google.android.gms.common.internal.zzac.zzy(metadataBundle);
        this.IV = contents;
        this.Jh = num;
        this.HE = str;
        this.Jj = i2;
        this.IN = z;
        this.Jk = i3;
        this.HH = str2;
    }

    public CreateFileRequest(DriveId driveId, MetadataBundle metadataBundle, int i, int i2, com.google.android.gms.drive.zzh zzhVar) {
        this(2, driveId, metadataBundle, null, Integer.valueOf(i2), zzhVar.zzbbb(), zzhVar.zzbba(), zzhVar.zzbbc(), i, zzhVar.zzbbe());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzn.zza(this, parcel, i);
    }
}
