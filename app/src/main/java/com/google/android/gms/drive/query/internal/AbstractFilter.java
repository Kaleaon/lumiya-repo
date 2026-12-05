package com.google.android.gms.drive.query.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.Filter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractFilter extends AbstractSafeParcelable implements Filter {
    public String toString() {
        return String.format("Filter[%s]", zza(new com.google.android.gms.drive.query.zzc()));
    }
}
