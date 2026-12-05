package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.drive.internal.zzab;
import com.google.android.gms.drive.internal.zzw;
import com.google.android.gms.drive.internal.zzy;
import com.google.android.gms.drive.internal.zzz;
import com.google.android.gms.internal.zzarj;
import com.google.android.gms.internal.zzark;
import com.google.android.gms.internal.zzsn;
import com.google.android.gms.internal.zzso;

/* JADX INFO: loaded from: classes3.dex */
public class DriveId extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveId> CREATOR = new zze();
    public static final int RESOURCE_TYPE_FILE = 0;
    public static final int RESOURCE_TYPE_FOLDER = 1;
    public static final int RESOURCE_TYPE_UNKNOWN = -1;
    final long Hd;
    private volatile String Hf;
    final String Hu;
    final long Hv;
    final int Hw;
    private volatile String Hx;
    final int mVersionCode;

    DriveId(int i, String str, long j, long j2, int i2) {
        this.Hf = null;
        this.Hx = null;
        this.mVersionCode = i;
        this.Hu = str;
        zzac.zzbs(!"".equals(str));
        zzac.zzbs((str == null && j == -1) ? false : true);
        this.Hv = j;
        this.Hd = j2;
        this.Hw = i2;
    }

    public DriveId(String str, long j, long j2, int i) {
        this(1, str, j, j2, i);
    }

    public static DriveId decodeFromString(String str) {
        boolean zStartsWith = str.startsWith("DriveId:");
        String strValueOf = String.valueOf(str);
        zzac.zzb(zStartsWith, strValueOf.length() != 0 ? "Invalid DriveId: ".concat(strValueOf) : new String("Invalid DriveId: "));
        return zzs(Base64.decode(str.substring("DriveId:".length()), 10));
    }

    private byte[] zzbaz() {
        zzso zzsoVar = new zzso();
        zzsoVar.Lo = this.Hv;
        zzsoVar.Ll = this.Hd;
        return zzark.zzf(zzsoVar);
    }

    public static DriveId zzin(String str) {
        zzac.zzy(str);
        return new DriveId(str, -1L, -1L, -1);
    }

    static DriveId zzs(byte[] bArr) {
        try {
            zzsn zzsnVarZzt = zzsn.zzt(bArr);
            return new DriveId(zzsnVarZzt.versionCode, "".equals(zzsnVarZzt.Ln) ? null : zzsnVarZzt.Ln, zzsnVarZzt.Lo, zzsnVarZzt.Ll, zzsnVarZzt.Lp);
        } catch (zzarj e) {
            throw new IllegalArgumentException();
        }
    }

    public DriveFile asDriveFile() {
        if (this.Hw == 1) {
            throw new IllegalStateException("This DriveId corresponds to a folder. Call asDriveFolder instead.");
        }
        return new zzw(this);
    }

    public DriveFolder asDriveFolder() {
        if (this.Hw == 0) {
            throw new IllegalStateException("This DriveId corresponds to a file. Call asDriveFile instead.");
        }
        return new zzy(this);
    }

    public DriveResource asDriveResource() {
        if (this.Hw == 1) {
            return asDriveFolder();
        }
        return this.Hw == 0 ? asDriveFile() : new zzab(this);
    }

    public final String encodeToString() {
        if (this.Hf == null) {
            String strEncodeToString = Base64.encodeToString(zzbat(), 10);
            String strValueOf = String.valueOf("DriveId:");
            String strValueOf2 = String.valueOf(strEncodeToString);
            this.Hf = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        return this.Hf;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DriveId)) {
            return false;
        }
        DriveId driveId = (DriveId) obj;
        if (driveId.Hd != this.Hd) {
            return false;
        }
        if (driveId.Hv == -1 && this.Hv == -1) {
            return driveId.Hu.equals(this.Hu);
        }
        if (this.Hu == null || driveId.Hu == null) {
            return driveId.Hv == this.Hv;
        }
        if (driveId.Hv != this.Hv) {
            return false;
        }
        if (driveId.Hu.equals(this.Hu)) {
            return true;
        }
        zzz.zzaf("DriveId", "Unexpected unequal resourceId for same DriveId object.");
        return false;
    }

    public String getResourceId() {
        return this.Hu;
    }

    public int getResourceType() {
        return this.Hw;
    }

    public int hashCode() {
        if (this.Hv == -1) {
            return this.Hu.hashCode();
        }
        String strValueOf = String.valueOf(String.valueOf(this.Hd));
        String strValueOf2 = String.valueOf(String.valueOf(this.Hv));
        return (strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf)).hashCode();
    }

    public final String toInvariantString() {
        if (this.Hx == null) {
            this.Hx = Base64.encodeToString(zzbaz(), 10);
        }
        return this.Hx;
    }

    public String toString() {
        return encodeToString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    final byte[] zzbat() {
        zzsn zzsnVar = new zzsn();
        zzsnVar.versionCode = this.mVersionCode;
        zzsnVar.Ln = this.Hu == null ? "" : this.Hu;
        zzsnVar.Lo = this.Hv;
        zzsnVar.Ll = this.Hd;
        zzsnVar.Lp = this.Hw;
        return zzark.zzf(zzsnVar);
    }
}
