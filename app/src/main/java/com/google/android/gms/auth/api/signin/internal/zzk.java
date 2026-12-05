package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public class zzk {
    private static final Lock hI = new ReentrantLock();
    private static zzk hJ;
    private final Lock hK = new ReentrantLock();
    private final SharedPreferences hL;

    zzk(Context context) {
        this.hL = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static zzk zzbd(Context context) {
        zzac.zzy(context);
        hI.lock();
        try {
            if (hJ == null) {
                hJ = new zzk(context.getApplicationContext());
            }
            return hJ;
        } finally {
            hI.unlock();
        }
    }

    private String zzy(String str, String str2) {
        String strValueOf = String.valueOf(":");
        return new StringBuilder(String.valueOf(str).length() + 0 + String.valueOf(strValueOf).length() + String.valueOf(str2).length()).append(str).append(strValueOf).append(str2).toString();
    }

    void zza(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzac.zzy(googleSignInAccount);
        zzac.zzy(googleSignInOptions);
        String strZzahf = googleSignInAccount.zzahf();
        zzx(zzy("googleSignInAccount", strZzahf), googleSignInAccount.zzahh());
        zzx(zzy("googleSignInOptions", strZzahf), googleSignInOptions.zzahg());
    }

    public GoogleSignInAccount zzaic() {
        return zzga(zzgc("defaultGoogleSignInAccount"));
    }

    public GoogleSignInOptions zzaid() {
        return zzgb(zzgc("defaultGoogleSignInAccount"));
    }

    public void zzaie() {
        String strZzgc = zzgc("defaultGoogleSignInAccount");
        zzge("defaultGoogleSignInAccount");
        zzgd(strZzgc);
    }

    public void zzb(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzac.zzy(googleSignInAccount);
        zzac.zzy(googleSignInOptions);
        zzx("defaultGoogleSignInAccount", googleSignInAccount.zzahf());
        zza(googleSignInAccount, googleSignInOptions);
    }

    GoogleSignInAccount zzga(String str) {
        String strZzgc;
        if (TextUtils.isEmpty(str) || (strZzgc = zzgc(zzy("googleSignInAccount", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.zzfw(strZzgc);
        } catch (JSONException e) {
            return null;
        }
    }

    GoogleSignInOptions zzgb(String str) {
        String strZzgc;
        if (TextUtils.isEmpty(str) || (strZzgc = zzgc(zzy("googleSignInOptions", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.zzfy(strZzgc);
        } catch (JSONException e) {
            return null;
        }
    }

    protected String zzgc(String str) {
        this.hK.lock();
        try {
            return this.hL.getString(str, null);
        } finally {
            this.hK.unlock();
        }
    }

    void zzgd(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzge(zzy("googleSignInAccount", str));
        zzge(zzy("googleSignInOptions", str));
    }

    protected void zzge(String str) {
        this.hK.lock();
        try {
            this.hL.edit().remove(str).apply();
        } finally {
            this.hK.unlock();
        }
    }

    protected void zzx(String str, String str2) {
        this.hK.lock();
        try {
            this.hL.edit().putString(str, str2).apply();
        } finally {
            this.hK.unlock();
        }
    }
}
