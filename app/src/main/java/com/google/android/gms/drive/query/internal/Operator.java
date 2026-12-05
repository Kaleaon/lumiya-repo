package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class Operator extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Operator> CREATOR = new zzn();
    public static final Operator Ni = new Operator("=");
    public static final Operator Nj = new Operator("<");
    public static final Operator Nk = new Operator("<=");
    public static final Operator Nl = new Operator(">");
    public static final Operator Nm = new Operator(">=");
    public static final Operator Nn = new Operator("and");
    public static final Operator No = new Operator("or");
    public static final Operator Np = new Operator("not");
    public static final Operator Nq = new Operator("contains");
    final String mTag;
    final int mVersionCode;

    Operator(int i, String str) {
        this.mVersionCode = i;
        this.mTag = str;
    }

    private Operator(String str) {
        this(1, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Operator operator = (Operator) obj;
            if (this.mTag == null) {
                return operator.mTag == null;
            }
            return this.mTag.equals(operator.mTag);
        }
        return false;
    }

    public String getTag() {
        return this.mTag;
    }

    public int hashCode() {
        return (this.mTag == null ? 0 : this.mTag.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzn.zza(this, parcel, i);
    }
}
