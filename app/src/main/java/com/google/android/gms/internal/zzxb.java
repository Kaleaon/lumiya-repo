package com.google.android.gms.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class zzxb {
    private final String EA;
    private final String Ey;
    private final PowerManager.WakeLock aAp;
    private final int aAq;
    private final String aAr;
    private boolean aAs;
    private int aAt;
    private int aAu;
    private WorkSource agC;
    private final Context mContext;
    private static String TAG = "WakeLock";
    private static String aAo = "*gcore*:";
    private static boolean DEBUG = false;

    public zzxb(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzxb(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, str2, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    public zzxb(Context context, int i, String str, String str2, String str3, String str4) {
        this.aAs = true;
        com.google.android.gms.common.internal.zzac.zzh(str, "Wake lock name can NOT be empty");
        this.aAq = i;
        this.aAr = str2;
        this.EA = str4;
        this.mContext = context.getApplicationContext();
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.Ey = str;
        } else {
            String strValueOf = String.valueOf(aAo);
            String strValueOf2 = String.valueOf(str);
            this.Ey = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        }
        this.aAp = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (com.google.android.gms.common.util.zzz.zzcp(this.mContext)) {
            this.agC = com.google.android.gms.common.util.zzz.zzy(context, com.google.android.gms.common.util.zzw.zzij(str3) ? context.getPackageName() : str3);
            zzc(this.agC);
        }
    }

    private void zzd(WorkSource workSource) {
        try {
            this.aAp.setWorkSource(workSource);
        } catch (IllegalArgumentException e) {
            Log.wtf(TAG, e.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x0044, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x001f, B:14:0x0042, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    private void zzm(String str, long j) {
        boolean zZzop = zzop(str);
        String strZzp = zzp(str, zZzop);
        synchronized (this) {
            if (this.aAs) {
                int i = this.aAt;
                this.aAt = i + 1;
                if (i == 0 || zZzop) {
                    com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 7, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC), j);
                    this.aAu++;
                } else if (!this.aAs && this.aAu == 0) {
                    com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 7, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC), j);
                    this.aAu++;
                }
            } else if (!this.aAs) {
                com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 7, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC), j);
                this.aAu++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x0045, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:13:0x0020, B:14:0x0043, B:9:0x0017, B:11:0x001b), top: B:19:0x0009 }] */
    private void zzoo(String str) {
        boolean zZzop = zzop(str);
        String strZzp = zzp(str, zZzop);
        synchronized (this) {
            if (this.aAs) {
                int i = this.aAt - 1;
                this.aAt = i;
                if (i == 0 || zZzop) {
                    com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 8, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC));
                    this.aAu--;
                } else if (!this.aAs && this.aAu == 1) {
                    com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 8, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC));
                    this.aAu--;
                }
            } else if (!this.aAs) {
                com.google.android.gms.common.stats.zzh.zzaxf().zza(this.mContext, com.google.android.gms.common.stats.zzf.zza(this.aAp, strZzp), 8, this.Ey, strZzp, this.EA, this.aAq, com.google.android.gms.common.util.zzz.zzb(this.agC));
                this.aAu--;
            }
        }
    }

    private boolean zzop(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.aAr)) ? false : true;
    }

    private String zzp(String str, boolean z) {
        return (this.aAs && z) ? str : this.aAr;
    }

    public void acquire(long j) {
        if (!com.google.android.gms.common.util.zzs.zzaxn() && this.aAs) {
            String str = TAG;
            String strValueOf = String.valueOf(this.Ey);
            Log.wtf(str, strValueOf.length() != 0 ? "Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: ".concat(strValueOf) : new String("Do not acquire with timeout on reference counted WakeLocks before ICS. wakelock: "));
        }
        zzm(null, j);
        this.aAp.acquire(j);
    }

    public boolean isHeld() {
        return this.aAp.isHeld();
    }

    public void release() {
        zzoo(null);
        this.aAp.release();
    }

    public void setReferenceCounted(boolean z) {
        this.aAp.setReferenceCounted(z);
        this.aAs = z;
    }

    public void zzc(WorkSource workSource) {
        if (workSource == null || !com.google.android.gms.common.util.zzz.zzcp(this.mContext)) {
            return;
        }
        if (this.agC != null) {
            this.agC.add(workSource);
        } else {
            this.agC = workSource;
        }
        zzd(this.agC);
    }
}
