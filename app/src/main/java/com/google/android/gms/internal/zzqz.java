package com.google.android.gms.internal;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;

/* JADX INFO: loaded from: classes3.dex */
public class zzqz {
    private final Object yX;

    public zzqz(Activity activity) {
        com.google.android.gms.common.internal.zzac.zzb(activity, "Activity must not be null");
        com.google.android.gms.common.internal.zzac.zzb(com.google.android.gms.common.util.zzs.zzaxk() || (activity instanceof FragmentActivity), "This Activity is not supported before platform version 11 (3.0 Honeycomb). Please use FragmentActivity instead.");
        this.yX = activity;
    }

    public boolean zzasn() {
        return this.yX instanceof FragmentActivity;
    }

    public Activity zzaso() {
        return (Activity) this.yX;
    }

    public FragmentActivity zzasp() {
        return (FragmentActivity) this.yX;
    }
}
