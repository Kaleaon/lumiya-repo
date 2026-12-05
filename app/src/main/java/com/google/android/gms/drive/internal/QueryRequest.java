package com.google.android.gms.drive.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.Query;

/* JADX INFO: loaded from: classes3.dex */
public class QueryRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<QueryRequest> CREATOR = new zzbl();
    final Query Lg;
    final int mVersionCode;

    QueryRequest(int i, Query query) {
        this.mVersionCode = i;
        this.Lg = query;
    }

    public QueryRequest(Query query) {
        this(1, query);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbl.zza(this, parcel, i);
    }
}
