package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class FieldWithSortOrder extends AbstractSafeParcelable {
    public static final zzc CREATOR = new zzc();
    final String Lq;
    final boolean MU;
    final int mVersionCode;

    FieldWithSortOrder(int i, String str, boolean z) {
        this.mVersionCode = i;
        this.Lq = str;
        this.MU = z;
    }

    public FieldWithSortOrder(String str, boolean z) {
        this(1, str, z);
    }

    public String toString() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[2];
        objArr[0] = this.Lq;
        objArr[1] = this.MU ? "ASC" : "DESC";
        return String.format(locale, "FieldWithSortOrder[%s %s]", objArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
