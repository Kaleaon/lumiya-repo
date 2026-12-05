package com.google.android.gms.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzaj;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzqw {
    private static zzqw yP;
    private static Object zzaok = new Object();
    private final String yQ;
    private final Status yR;
    private final String yS;
    private final String yT;
    private final String yU;
    private final boolean yV;
    private final boolean yW;
    private final String zzcpe;

    zzqw(Context context) {
        boolean z = true;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("google_app_measurement_enable", "integer", resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
        if (identifier != 0) {
            boolean z2 = resources.getInteger(identifier) != 0;
            this.yW = z2 ? false : true;
            z = z2;
        } else {
            this.yW = false;
        }
        this.yV = z;
        zzaj zzajVar = new zzaj(context);
        this.yS = zzajVar.getString("firebase_database_url");
        this.yU = zzajVar.getString("google_storage_bucket");
        this.yT = zzajVar.getString("gcm_defaultSenderId");
        this.yQ = zzajVar.getString("google_api_key");
        String strZzcg = com.google.android.gms.common.internal.zzaa.zzcg(context);
        strZzcg = strZzcg == null ? zzajVar.getString("google_app_id") : strZzcg;
        if (TextUtils.isEmpty(strZzcg)) {
            this.yR = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
            this.zzcpe = null;
        } else {
            this.zzcpe = strZzcg;
            this.yR = Status.vY;
        }
    }

    zzqw(String str, boolean z) {
        this(str, z, null, null, null);
    }

    zzqw(String str, boolean z, String str2, String str3, String str4) {
        this.zzcpe = str;
        this.yQ = null;
        this.yR = Status.vY;
        this.yV = z;
        this.yW = !z;
        this.yS = str2;
        this.yT = str4;
        this.yU = str3;
    }

    public static String zzasl() {
        return zzhf("getGoogleAppId").zzcpe;
    }

    public static boolean zzasm() {
        return zzhf("isMeasurementExplicitlyDisabled").yW;
    }

    public static Status zzb(Context context, String str, boolean z) {
        Status statusZzhe;
        com.google.android.gms.common.internal.zzac.zzb(context, "Context must not be null.");
        com.google.android.gms.common.internal.zzac.zzh(str, "App ID must be nonempty.");
        synchronized (zzaok) {
            if (yP != null) {
                statusZzhe = yP.zzhe(str);
            } else {
                yP = new zzqw(str, z);
                statusZzhe = yP.yR;
            }
        }
        return statusZzhe;
    }

    public static Status zzcb(Context context) {
        Status status;
        com.google.android.gms.common.internal.zzac.zzb(context, "Context must not be null.");
        synchronized (zzaok) {
            if (yP == null) {
                yP = new zzqw(context);
            }
            status = yP.yR;
        }
        return status;
    }

    private static zzqw zzhf(String str) {
        zzqw zzqwVar;
        synchronized (zzaok) {
            if (yP == null) {
                throw new IllegalStateException(new StringBuilder(String.valueOf(str).length() + 34).append("Initialize must be called before ").append(str).append(".").toString());
            }
            zzqwVar = yP;
        }
        return zzqwVar;
    }

    Status zzhe(String str) {
        if (this.zzcpe == null || this.zzcpe.equals(str)) {
            return Status.vY;
        }
        String str2 = this.zzcpe;
        return new Status(10, new StringBuilder(String.valueOf(str2).length() + 97).append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '").append(str2).append("'.").toString());
    }
}
