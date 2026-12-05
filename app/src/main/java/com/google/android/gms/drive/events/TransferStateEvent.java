package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.drive.events.internal.TransferProgressData;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferStateEvent extends AbstractSafeParcelable implements DriveEvent {
    public static final Parcelable.Creator<TransferStateEvent> CREATOR = new zzp();
    final List<TransferProgressData> IE;
    final String fs;
    final int mVersionCode;

    TransferStateEvent(int i, String str, List<TransferProgressData> list) {
        this.mVersionCode = i;
        this.fs = str;
        this.IE = list;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        TransferStateEvent transferStateEvent = (TransferStateEvent) obj;
        return zzab.equal(this.fs, transferStateEvent.fs) && zzab.equal(this.IE, transferStateEvent.IE);
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public int getType() {
        return 7;
    }

    public int hashCode() {
        return zzab.hashCode(this.fs, this.IE);
    }

    public String toString() {
        return String.format("TransferStateEvent[%s]", TextUtils.join("','", this.IE));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
