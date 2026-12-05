package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzac;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class DriveSpace extends AbstractSafeParcelable {
    private final String mName;
    final int mVersionCode;
    public static final Parcelable.Creator<DriveSpace> CREATOR = new zzg();
    public static final DriveSpace Hy = new DriveSpace("DRIVE");
    public static final DriveSpace Hz = new DriveSpace("APP_DATA_FOLDER");
    public static final DriveSpace HA = new DriveSpace("PHOTOS");
    public static final Set<DriveSpace> HB = com.google.android.gms.common.util.zzf.zza(Hy, Hz, HA);
    public static final String HC = TextUtils.join(",", HB.toArray());
    private static final Pattern HD = Pattern.compile("[A-Z0-9_]*");

    DriveSpace(int i, String str) {
        this.mVersionCode = i;
        this.mName = (String) zzac.zzy(str);
    }

    private DriveSpace(String str) {
        this(1, str);
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != DriveSpace.class) {
            return false;
        }
        return this.mName.equals(((DriveSpace) obj).mName);
    }

    public String getName() {
        return this.mName;
    }

    public int hashCode() {
        return 1247068382 ^ this.mName.hashCode();
    }

    public String toString() {
        return this.mName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}
