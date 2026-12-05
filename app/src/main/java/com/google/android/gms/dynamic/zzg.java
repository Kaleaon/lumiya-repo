package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzac;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzg<T> {
    private final String Ot;
    private T Ou;

    public static class zza extends Exception {
        public zza(String str) {
            super(str);
        }

        public zza(String str, Throwable th) {
            super(str, th);
        }
    }

    protected zzg(String str) {
        this.Ot = str;
    }

    protected abstract T zzc(IBinder iBinder);

    protected final T zzcu(Context context) throws zza {
        if (this.Ou == null) {
            zzac.zzy(context);
            Context remoteContext = com.google.android.gms.common.zze.getRemoteContext(context);
            if (remoteContext == null) {
                throw new zza("Could not get remote context.");
            }
            try {
                this.Ou = zzc((IBinder) remoteContext.getClassLoader().loadClass(this.Ot).newInstance());
            } catch (ClassNotFoundException e) {
                throw new zza("Could not load creator class.", e);
            } catch (IllegalAccessException e2) {
                throw new zza("Could not access creator.", e2);
            } catch (InstantiationException e3) {
                throw new zza("Could not instantiate creator.", e3);
            }
        }
        return this.Ou;
    }
}
