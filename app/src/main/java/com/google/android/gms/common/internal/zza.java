package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class zza extends zzr.zza {
    int AV;

    public static Account zza(zzr zzrVar) {
        Account account = null;
        if (zzrVar != null) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                account = zzrVar.getAccount();
            } catch (RemoteException e) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
        return account;
    }

    public boolean equals(Object obj) {
        Account account = null;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zza)) {
            return false;
        }
        return account.equals(null);
    }

    @Override // com.google.android.gms.common.internal.zzr
    public Account getAccount() {
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.AV) {
            if (!com.google.android.gms.common.zze.zzf(null, callingUid)) {
                throw new SecurityException("Caller is not GooglePlayServices");
            }
            this.AV = callingUid;
        }
        return null;
    }
}
