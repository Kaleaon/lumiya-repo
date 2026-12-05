package com.google.android.gms.common.util;

import android.os.Binder;
import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzt {
    private static String EY = null;

    public static String zzaxx() {
        return zzhl(Binder.getCallingPid());
    }

    public static String zzaxy() {
        if (EY == null) {
            EY = zzhl(Process.myPid());
        }
        return EY;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private static String zzhl(int i) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String strTrim = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(new StringBuilder(25).append("/proc/").append(i).append("/cmdline").toString()));
            try {
                try {
                    strTrim = bufferedReader.readLine().trim();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e) {
                            Log.w("ProcessUtils", e.getMessage(), e);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e2) {
                            Log.w("ProcessUtils", e2.getMessage(), e2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                Log.e("ProcessUtils", e.getMessage(), e);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e4) {
                        Log.w("ProcessUtils", e4.getMessage(), e4);
                    }
                }
            }
        } catch (IOException e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            throw th;
        }
        return strTrim;
    }
}
