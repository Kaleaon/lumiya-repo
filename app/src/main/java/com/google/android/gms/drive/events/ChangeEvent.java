package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.DriveId;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class ChangeEvent extends AbstractSafeParcelable implements ResourceEvent {
    public static final Parcelable.Creator<ChangeEvent> CREATOR = new zza();
    final DriveId Hi;
    final int Ig;
    final int mVersionCode;

    ChangeEvent(int i, DriveId driveId, int i2) {
        this.mVersionCode = i;
        this.Hi = driveId;
        this.Ig = i2;
    }

    @Override // com.google.android.gms.drive.events.ResourceEvent
    public DriveId getDriveId() {
        return this.Hi;
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public int getType() {
        return 1;
    }

    public boolean hasBeenDeleted() {
        return (this.Ig & 4) != 0;
    }

    public boolean hasContentChanged() {
        return (this.Ig & 2) != 0;
    }

    public boolean hasMetadataChanged() {
        return (this.Ig & 1) != 0;
    }

    public String toString() {
        return String.format(Locale.US, "ChangeEvent [id=%s,changeFlags=%x]", this.Hi, Integer.valueOf(this.Ig));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
