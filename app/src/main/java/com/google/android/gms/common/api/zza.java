package com.google.android.gms.common.api;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class zza extends Exception {
    protected final Status fp;

    public zza(@NonNull Status status) {
        super(status.getStatusMessage());
        this.fp = status;
    }
}
