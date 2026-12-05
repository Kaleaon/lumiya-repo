package com.google.android.gms.internal;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class zzse {
    private final String CR;
    private final com.google.android.gms.common.internal.zzq Dk;
    private final int bX;
    private final String mTag;

    private zzse(String str, String str2) {
        this.CR = str2;
        this.mTag = str;
        this.Dk = new com.google.android.gms.common.internal.zzq(str);
        this.bX = getLogLevel();
    }

    public zzse(String str, String... strArr) {
        this(str, zzd(strArr));
    }

    private int getLogLevel() {
        if (Build.VERSION.SDK_INT == 23) {
            String strValueOf = String.valueOf(this.mTag);
            String property = System.getProperty(strValueOf.length() != 0 ? "log.tag.".concat(strValueOf) : new String("log.tag."));
            if (property != null) {
                switch (property) {
                    case "VERBOSE":
                        return 2;
                    case "DEBUG":
                        return 3;
                    case "INFO":
                        return 4;
                    case "WARN":
                        return 5;
                    case "ERROR":
                        return 6;
                    case "ASSERT":
                        return 7;
                    case "SUPPRESS":
                        return Integer.MAX_VALUE;
                    default:
                        return 4;
                }
            }
        }
        int i = 2;
        while (7 >= i && !Log.isLoggable(this.mTag, i)) {
            i++;
        }
        return i;
    }

    private static String zzd(String... strArr) {
        if (strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (String str : strArr) {
            if (sb.length() > 1) {
                sb.append(",");
            }
            sb.append(str);
        }
        sb.append(']').append(' ');
        return sb.toString();
    }

    protected String format(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return this.CR.concat(str);
    }

    public void zza(String str, Object... objArr) {
        if (zzbf(2)) {
            Log.v(this.mTag, format(str, objArr));
        }
    }

    public boolean zzbf(int i) {
        return this.bX <= i;
    }

    public void zze(String str, Object... objArr) {
        Log.i(this.mTag, format(str, objArr));
    }

    public void zzf(String str, Object... objArr) {
        Log.w(this.mTag, format(str, objArr));
    }
}
