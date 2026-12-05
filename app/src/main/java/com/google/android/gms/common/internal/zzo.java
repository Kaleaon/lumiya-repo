package com.google.android.gms.common.internal;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends zzn implements Handler.Callback {
    private final HashMap<zza, zzb> CB = new HashMap<>();
    private final com.google.android.gms.common.stats.zzb CC = com.google.android.gms.common.stats.zzb.zzawu();
    private final long CD = 5000;
    private final Handler mHandler;
    private final Context zzask;

    private static final class zza {
        private final String CE;
        private final ComponentName CF;
        private final String V;

        public zza(ComponentName componentName) {
            this.V = null;
            this.CE = null;
            this.CF = (ComponentName) zzac.zzy(componentName);
        }

        public zza(String str, String str2) {
            this.V = zzac.zzhz(str);
            this.CE = zzac.zzhz(str2);
            this.CF = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return zzab.equal(this.V, zzaVar.V) && zzab.equal(this.CF, zzaVar.CF);
        }

        public int hashCode() {
            return zzab.hashCode(this.V, this.CF);
        }

        public String toString() {
            return this.V == null ? this.CF.flattenToString() : this.V;
        }

        public Intent zzauv() {
            return this.V != null ? new Intent(this.V).setPackage(this.CE) : new Intent().setComponent(this.CF);
        }
    }

    private final class zzb {
        private IBinder Bz;
        private ComponentName CF;
        private boolean CI;
        private final zza CJ;
        private final zza CG = new zza();
        private final Set<ServiceConnection> CH = new HashSet();
        private int mState = 2;

        public class zza implements ServiceConnection {
            public zza() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (zzo.this.CB) {
                    zzb.this.Bz = iBinder;
                    zzb.this.CF = componentName;
                    Iterator it = zzb.this.CH.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                    }
                    zzb.this.mState = 1;
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                synchronized (zzo.this.CB) {
                    zzb.this.Bz = null;
                    zzb.this.CF = componentName;
                    Iterator it = zzb.this.CH.iterator();
                    while (it.hasNext()) {
                        ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                    }
                    zzb.this.mState = 2;
                }
            }
        }

        public zzb(zza zzaVar) {
            this.CJ = zzaVar;
        }

        public IBinder getBinder() {
            return this.Bz;
        }

        public ComponentName getComponentName() {
            return this.CF;
        }

        public int getState() {
            return this.mState;
        }

        public boolean isBound() {
            return this.CI;
        }

        public void zza(ServiceConnection serviceConnection, String str) {
            zzo.this.CC.zza(zzo.this.zzask, serviceConnection, str, this.CJ.zzauv());
            this.CH.add(serviceConnection);
        }

        public boolean zza(ServiceConnection serviceConnection) {
            return this.CH.contains(serviceConnection);
        }

        public boolean zzauw() {
            return this.CH.isEmpty();
        }

        public void zzb(ServiceConnection serviceConnection, String str) {
            zzo.this.CC.zzb(zzo.this.zzask, serviceConnection);
            this.CH.remove(serviceConnection);
        }

        @TargetApi(14)
        public void zzhu(String str) {
            this.mState = 3;
            this.CI = zzo.this.CC.zza(zzo.this.zzask, str, this.CJ.zzauv(), this.CG, 129);
            if (this.CI) {
                return;
            }
            this.mState = 2;
            try {
                zzo.this.CC.zza(zzo.this.zzask, this.CG);
            } catch (IllegalArgumentException e) {
            }
        }

        public void zzhv(String str) {
            zzo.this.CC.zza(zzo.this.zzask, this.CG);
            this.CI = false;
            this.mState = 2;
        }
    }

    zzo(Context context) {
        this.zzask = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    private boolean zza(zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean zIsBound;
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.CB) {
            zzb zzbVar = this.CB.get(zzaVar);
            if (zzbVar != null) {
                this.mHandler.removeMessages(0, zzbVar);
                if (!zzbVar.zza(serviceConnection)) {
                    zzbVar.zza(serviceConnection, str);
                    switch (zzbVar.getState()) {
                        case 1:
                            serviceConnection.onServiceConnected(zzbVar.getComponentName(), zzbVar.getBinder());
                            break;
                        case 2:
                            zzbVar.zzhu(str);
                            break;
                    }
                } else {
                    String strValueOf = String.valueOf(zzaVar);
                    throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 81).append("Trying to bind a GmsServiceConnection that was already connected before.  config=").append(strValueOf).toString());
                }
            } else {
                zzbVar = new zzb(zzaVar);
                zzbVar.zza(serviceConnection, str);
                zzbVar.zzhu(str);
                this.CB.put(zzaVar, zzbVar);
            }
            zIsBound = zzbVar.isBound();
        }
        return zIsBound;
    }

    private void zzb(zza zzaVar, ServiceConnection serviceConnection, String str) {
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.CB) {
            zzb zzbVar = this.CB.get(zzaVar);
            if (zzbVar == null) {
                String strValueOf = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 50).append("Nonexistent connection status for service config: ").append(strValueOf).toString());
            }
            if (!zzbVar.zza(serviceConnection)) {
                String strValueOf2 = String.valueOf(zzaVar);
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf2).length() + 76).append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=").append(strValueOf2).toString());
            }
            zzbVar.zzb(serviceConnection, str);
            if (zzbVar.zzauw()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzbVar), this.CD);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 0:
                zzb zzbVar = (zzb) message.obj;
                synchronized (this.CB) {
                    if (zzbVar.zzauw()) {
                        if (zzbVar.isBound()) {
                            zzbVar.zzhv("GmsClientSupervisor");
                        }
                        this.CB.remove(zzbVar.CJ);
                    }
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.common.internal.zzn
    public boolean zza(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return zza(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public boolean zza(String str, String str2, ServiceConnection serviceConnection, String str3) {
        return zza(new zza(str, str2), serviceConnection, str3);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public void zzb(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        zzb(new zza(componentName), serviceConnection, str);
    }

    @Override // com.google.android.gms.common.internal.zzn
    public void zzb(String str, String str2, ServiceConnection serviceConnection, String str3) {
        zzb(new zza(str, str2), serviceConnection, str3);
    }
}
