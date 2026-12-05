package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CheckResourceIdsExistRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CheckResourceIdsExistRequest> CREATOR = new zzg();
    private final List<String> IS;
    private final int mVersionCode;

    CheckResourceIdsExistRequest(int i, List<String> list) {
        this.mVersionCode = i;
        this.IS = list;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }

    public List<String> zzbcb() {
        return this.IS;
    }
}
