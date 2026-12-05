package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.events.ChangesAvailableOptions;
import com.google.android.gms.drive.events.TransferProgressOptions;
import com.google.android.gms.drive.events.TransferStateOptions;

/* JADX INFO: loaded from: classes3.dex */
public class AddEventListenerRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AddEventListenerRequest> CREATOR = new zza();
    final int DN;
    final DriveId Hi;
    final TransferStateOptions II;
    final TransferProgressOptions IJ;
    final ChangesAvailableOptions Ih;
    final int mVersionCode;

    public AddEventListenerRequest(int i, DriveId driveId) {
        this(1, (DriveId) com.google.android.gms.common.internal.zzac.zzy(driveId), i, null, null, null);
    }

    AddEventListenerRequest(int i, DriveId driveId, int i2, ChangesAvailableOptions changesAvailableOptions, TransferStateOptions transferStateOptions, TransferProgressOptions transferProgressOptions) {
        this.mVersionCode = i;
        this.Hi = driveId;
        this.DN = i2;
        this.Ih = changesAvailableOptions;
        this.II = transferStateOptions;
        this.IJ = transferProgressOptions;
    }

    public DriveId getDriveId() {
        return this.Hi;
    }

    public int getEventType() {
        return this.DN;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
