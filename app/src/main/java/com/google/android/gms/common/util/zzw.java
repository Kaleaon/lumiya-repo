package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class zzw {
    private static final Pattern EZ = Pattern.compile("\\$\\{(.*?)\\}");

    public static boolean zzij(String str) {
        return str == null || com.google.android.gms.common.internal.zzg.BB.zzb(str);
    }
}
