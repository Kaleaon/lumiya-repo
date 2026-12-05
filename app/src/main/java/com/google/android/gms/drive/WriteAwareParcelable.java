package com.google.android.gms.drive;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;

/* JADX INFO: loaded from: classes3.dex */
public abstract class WriteAwareParcelable extends AbstractSafeParcelable {
    private volatile transient boolean If = false;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzac.zzbr(!zzbbs());
        this.If = true;
        zzak(parcel, i);
    }

    protected abstract void zzak(Parcel parcel, int i);

    public final boolean zzbbs() {
        return this.If;
    }
}
