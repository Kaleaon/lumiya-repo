package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzark;
import com.google.android.gms.internal.zzsm;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeSequenceNumber extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ChangeSequenceNumber> CREATOR = new zza();
    final long Hc;
    final long Hd;
    final long He;
    private volatile String Hf = null;
    final int mVersionCode;

    ChangeSequenceNumber(int i, long j, long j2, long j3) {
        zzac.zzbs(j != -1);
        zzac.zzbs(j2 != -1);
        zzac.zzbs(j3 != -1);
        this.mVersionCode = i;
        this.Hc = j;
        this.Hd = j2;
        this.He = j3;
    }

    public final String encodeToString() {
        if (this.Hf == null) {
            String strEncodeToString = Base64.encodeToString(zzbat(), 10);
            String strValueOf = String.valueOf("ChangeSequenceNumber:");
            String strValueOf2 = String.valueOf(strEncodeToString);
            this.Hf = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        return this.Hf;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ChangeSequenceNumber)) {
            return false;
        }
        ChangeSequenceNumber changeSequenceNumber = (ChangeSequenceNumber) obj;
        return changeSequenceNumber.Hd == this.Hd && changeSequenceNumber.He == this.He && changeSequenceNumber.Hc == this.Hc;
    }

    public int hashCode() {
        String strValueOf = String.valueOf(String.valueOf(this.Hc));
        String strValueOf2 = String.valueOf(String.valueOf(this.Hd));
        String strValueOf3 = String.valueOf(String.valueOf(this.He));
        return new StringBuilder(String.valueOf(strValueOf).length() + 0 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length()).append(strValueOf).append(strValueOf2).append(strValueOf3).toString().hashCode();
    }

    public String toString() {
        return encodeToString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    final byte[] zzbat() {
        zzsm zzsmVar = new zzsm();
        zzsmVar.versionCode = this.mVersionCode;
        zzsmVar.Lk = this.Hc;
        zzsmVar.Ll = this.Hd;
        zzsmVar.Lm = this.He;
        return zzark.zzf(zzsmVar);
    }
}
