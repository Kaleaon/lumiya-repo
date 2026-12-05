package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* JADX INFO: loaded from: classes3.dex */
public class CreateFolderRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CreateFolderRequest> CREATOR = new zzo();
    final MetadataBundle Jg;
    final DriveId Ji;
    final int mVersionCode;

    CreateFolderRequest(int i, DriveId driveId, MetadataBundle metadataBundle) {
        this.mVersionCode = i;
        this.Ji = (DriveId) com.google.android.gms.common.internal.zzac.zzy(driveId);
        this.Jg = (MetadataBundle) com.google.android.gms.common.internal.zzac.zzy(metadataBundle);
    }

    public CreateFolderRequest(DriveId driveId, MetadataBundle metadataBundle) {
        this(1, driveId, metadataBundle);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzo.zza(this, parcel, i);
    }
}
