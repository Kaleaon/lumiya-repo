package com.google.android.gms.drive.realtime.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
public class ParcelableCollaborator extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ParcelableCollaborator> CREATOR = new zzq();
    final boolean Nt;
    final String Nu;
    final String Nv;
    final String ac;
    final String gV;
    final int mVersionCode;
    final boolean tN;
    final String zzcpl;

    ParcelableCollaborator(int i, boolean z, boolean z2, String str, String str2, String str3, String str4, String str5) {
        this.mVersionCode = i;
        this.Nt = z;
        this.tN = z2;
        this.zzcpl = str;
        this.ac = str2;
        this.gV = str3;
        this.Nu = str4;
        this.Nv = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ParcelableCollaborator) {
            return this.zzcpl.equals(((ParcelableCollaborator) obj).zzcpl);
        }
        return false;
    }

    public int hashCode() {
        return this.zzcpl.hashCode();
    }

    public String toString() {
        boolean z = this.Nt;
        boolean z2 = this.tN;
        String str = this.zzcpl;
        String str2 = this.ac;
        String str3 = this.gV;
        String str4 = this.Nu;
        String str5 = this.Nv;
        return new StringBuilder(String.valueOf(str).length() + 98 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length()).append("Collaborator [isMe=").append(z).append(", isAnonymous=").append(z2).append(", sessionId=").append(str).append(", userId=").append(str2).append(", displayName=").append(str3).append(", color=").append(str4).append(", photoUrl=").append(str5).append("]").toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzq.zza(this, parcel, i);
    }
}
