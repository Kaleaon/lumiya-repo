package com.google.android.gms.drive.metadata.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.UserMetadata;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public class zzq extends zzk<UserMetadata> {
    public zzq(String str, int i) {
        super(str, zzix(str), Collections.emptyList(), i);
    }

    private static String zzaj(String str, String str2) {
        return new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length()).append(str).append(".").append(str2).toString();
    }

    private String zziw(String str) {
        return zzaj(getName(), str);
    }

    private static Collection<String> zzix(String str) {
        return Arrays.asList(zzaj(str, "permissionId"), zzaj(str, "displayName"), zzaj(str, "picture"), zzaj(str, "isAuthenticatedUser"), zzaj(str, "emailAddress"));
    }

    @Override // com.google.android.gms.drive.metadata.zza
    protected boolean zzb(DataHolder dataHolder, int i, int i2) {
        return dataHolder.zzhm(zziw("permissionId")) && !dataHolder.zzi(zziw("permissionId"), i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.drive.metadata.zza
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public UserMetadata zzc(DataHolder dataHolder, int i, int i2) {
        String strZzd = dataHolder.zzd(zziw("permissionId"), i, i2);
        if (strZzd == null) {
            return null;
        }
        String strZzd2 = dataHolder.zzd(zziw("displayName"), i, i2);
        String strZzd3 = dataHolder.zzd(zziw("picture"), i, i2);
        Boolean boolValueOf = Boolean.valueOf(dataHolder.zze(zziw("isAuthenticatedUser"), i, i2));
        return new UserMetadata(strZzd, strZzd2, strZzd3, boolValueOf.booleanValue(), dataHolder.zzd(zziw("emailAddress"), i, i2));
    }
}
