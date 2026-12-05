package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferProgressOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TransferProgressOptions> CREATOR = new zzo();
    final int IC;
    final int mVersionCode;

    TransferProgressOptions(int i, int i2) {
        this.mVersionCode = i;
        this.IC = i2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return zzab.equal(Integer.valueOf(this.IC), Integer.valueOf(((TransferProgressOptions) obj).IC));
    }

    public int hashCode() {
        return zzab.hashCode(Integer.valueOf(this.IC));
    }

    public String toString() {
        return String.format(Locale.US, "TransferProgressOptions[type=%d]", Integer.valueOf(this.IC));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzo.zza(this, parcel, i);
    }
}
