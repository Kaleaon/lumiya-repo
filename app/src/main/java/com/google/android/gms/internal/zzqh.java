package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.lumiyaviewer.lumiya.slproto.avatar.SLMoveEvents;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes3.dex */
final class zzqh implements zzqy {
    private final Context mContext;
    private final zzqp wV;
    private final zzqr wW;
    private final zzqr wX;
    private final Map<Api.zzc<?>, zzqr> wY;
    private final Api.zze xa;
    private Bundle xb;
    private final Lock xf;
    private final Looper zzajn;
    private final Set<zzrl> wZ = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult xc = null;
    private ConnectionResult xd = null;
    private boolean xe = false;
    private int xg = 0;

    private class zza implements zzqy.zza {
        private zza() {
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzc(int i, boolean z) {
            zzqh.this.xf.lock();
            try {
                if (zzqh.this.xe || zzqh.this.xd == null || !zzqh.this.xd.isSuccess()) {
                    zzqh.this.xe = false;
                    zzqh.this.zzb(i, z);
                } else {
                    zzqh.this.xe = true;
                    zzqh.this.wX.onConnectionSuspended(i);
                }
            } finally {
                zzqh.this.xf.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzd(@NonNull ConnectionResult connectionResult) {
            zzqh.this.xf.lock();
            try {
                zzqh.this.xc = connectionResult;
                zzqh.this.zzarb();
            } finally {
                zzqh.this.xf.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzn(@Nullable Bundle bundle) {
            zzqh.this.xf.lock();
            try {
                zzqh.this.zzm(bundle);
                zzqh.this.xc = ConnectionResult.uJ;
                zzqh.this.zzarb();
            } finally {
                zzqh.this.xf.unlock();
            }
        }
    }

    private class zzb implements zzqy.zza {
        private zzb() {
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzc(int i, boolean z) {
            zzqh.this.xf.lock();
            try {
                if (zzqh.this.xe) {
                    zzqh.this.xe = false;
                    zzqh.this.zzb(i, z);
                } else {
                    zzqh.this.xe = true;
                    zzqh.this.wW.onConnectionSuspended(i);
                }
            } finally {
                zzqh.this.xf.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzd(@NonNull ConnectionResult connectionResult) {
            zzqh.this.xf.lock();
            try {
                zzqh.this.xd = connectionResult;
                zzqh.this.zzarb();
            } finally {
                zzqh.this.xf.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzqy.zza
        public void zzn(@Nullable Bundle bundle) {
            zzqh.this.xf.lock();
            try {
                zzqh.this.xd = ConnectionResult.uJ;
                zzqh.this.zzarb();
            } finally {
                zzqh.this.xf.unlock();
            }
        }
    }

    private zzqh(Context context, zzqp zzqpVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, Map<Api.zzc<?>, Api.zze> map2, com.google.android.gms.common.internal.zzh zzhVar, Api.zza<? extends zzwz, zzxa> zzaVar, Api.zze zzeVar, ArrayList<zzqf> arrayList, ArrayList<zzqf> arrayList2, Map<Api<?>, Integer> map3, Map<Api<?>, Integer> map4) {
        this.mContext = context;
        this.wV = zzqpVar;
        this.xf = lock;
        this.zzajn = looper;
        this.xa = zzeVar;
        this.wW = new zzqr(context, this.wV, lock, looper, zzcVar, map2, null, map4, null, arrayList2, new zza());
        this.wX = new zzqr(context, this.wV, lock, looper, zzcVar, map, zzhVar, map3, zzaVar, arrayList, new zzb());
        ArrayMap arrayMap = new ArrayMap();
        Iterator<Api.zzc<?>> it = map2.keySet().iterator();
        while (it.hasNext()) {
            arrayMap.put(it.next(), this.wW);
        }
        Iterator<Api.zzc<?>> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            arrayMap.put(it2.next(), this.wX);
        }
        this.wY = Collections.unmodifiableMap(arrayMap);
    }

    public static zzqh zza(Context context, zzqp zzqpVar, Lock lock, Looper looper, com.google.android.gms.common.zzc zzcVar, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzh zzhVar, Map<Api<?>, Integer> map2, Api.zza<? extends zzwz, zzxa> zzaVar, ArrayList<zzqf> arrayList) {
        Api.zze zzeVar = null;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api.zze value = entry.getValue();
            if (value.zzahs()) {
                zzeVar = value;
            }
            if (value.zzahd()) {
                arrayMap.put(entry.getKey(), value);
            } else {
                arrayMap2.put(entry.getKey(), value);
            }
        }
        com.google.android.gms.common.internal.zzac.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api<?> api : map2.keySet()) {
            Api.zzc<?> zzcVarZzapp = api.zzapp();
            if (arrayMap.containsKey(zzcVarZzapp)) {
                arrayMap3.put(api, map2.get(api));
            } else {
                if (!arrayMap2.containsKey(zzcVarZzapp)) {
                    throw new IllegalStateException("Each API in the apiTypeMap must have a corresponding client in the clients map.");
                }
                arrayMap4.put(api, map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (zzqf zzqfVar : arrayList) {
            if (arrayMap3.containsKey(zzqfVar.tv)) {
                arrayList2.add(zzqfVar);
            } else {
                if (!arrayMap4.containsKey(zzqfVar.tv)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the apiTypeMap");
                }
                arrayList3.add(zzqfVar);
            }
        }
        return new zzqh(context, zzqpVar, lock, looper, zzcVar, arrayMap, arrayMap2, zzhVar, zzaVar, zzeVar, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    private void zzara() {
        this.xd = null;
        this.xc = null;
        this.wW.connect();
        this.wX.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzarb() {
        if (zzc(this.xc)) {
            if (zzc(this.xd) || zzare()) {
                zzarc();
                return;
            }
            if (this.xd != null) {
                if (this.xg == 1) {
                    zzard();
                    return;
                } else {
                    zzb(this.xd);
                    this.wW.disconnect();
                    return;
                }
            }
            return;
        }
        if (this.xc != null && zzc(this.xd)) {
            this.wX.disconnect();
            zzb(this.xc);
        } else {
            if (this.xc == null || this.xd == null) {
                return;
            }
            ConnectionResult connectionResult = this.xc;
            if (this.wX.yo < this.wW.yo) {
                connectionResult = this.xd;
            }
            zzb(connectionResult);
        }
    }

    private void zzarc() {
        switch (this.xg) {
            case 2:
                this.wV.zzn(this.xb);
            case 1:
                zzard();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                break;
        }
        this.xg = 0;
    }

    private void zzard() {
        Iterator<zzrl> it = this.wZ.iterator();
        while (it.hasNext()) {
            it.next().zzahr();
        }
        this.wZ.clear();
    }

    private boolean zzare() {
        return this.xd != null && this.xd.getErrorCode() == 4;
    }

    @Nullable
    private PendingIntent zzarf() {
        if (this.xa == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, this.wV.getSessionId(), this.xa.zzaht(), SLMoveEvents.AGENT_CONTROL_AWAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(int i, boolean z) {
        this.wV.zzc(i, z);
        this.xd = null;
        this.xc = null;
    }

    private void zzb(ConnectionResult connectionResult) {
        switch (this.xg) {
            case 2:
                this.wV.zzd(connectionResult);
            case 1:
                zzard();
                break;
            default:
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                break;
        }
        this.xg = 0;
    }

    private static boolean zzc(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    private boolean zze(zzqc.zza<? extends Result, ? extends Api.zzb> zzaVar) {
        Object objZzapp = zzaVar.zzapp();
        com.google.android.gms.common.internal.zzac.zzb(this.wY.containsKey(objZzapp), "GoogleApiClient is not configured to use the API required for this call.");
        return this.wY.get(objZzapp).equals(this.wX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzm(Bundle bundle) {
        if (this.xb == null) {
            this.xb = bundle;
        } else if (bundle != null) {
            this.xb.putAll(bundle);
        }
    }

    @Override // com.google.android.gms.internal.zzqy
    public ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzqy
    public ConnectionResult blockingConnect(long j, @NonNull TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzqy
    public void connect() {
        this.xg = 2;
        this.xe = false;
        zzara();
    }

    @Override // com.google.android.gms.internal.zzqy
    public void disconnect() {
        this.xd = null;
        this.xc = null;
        this.xg = 0;
        this.wW.disconnect();
        this.wX.disconnect();
        zzard();
    }

    @Override // com.google.android.gms.internal.zzqy
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.wX.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.wW.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // com.google.android.gms.internal.zzqy
    @Nullable
    public ConnectionResult getConnectionResult(@NonNull Api<?> api) {
        if (this.wY.get(api.zzapp()).equals(this.wX)) {
            return zzare() ? new ConnectionResult(4, zzarf()) : this.wX.getConnectionResult(api);
        }
        return this.wW.getConnectionResult(api);
    }

    @Override // com.google.android.gms.internal.zzqy
    public boolean isConnected() {
        boolean z = true;
        this.xf.lock();
        try {
            if (!this.wW.isConnected() || (!zzaqz() && !zzare() && this.xg != 1)) {
                z = false;
            }
            return z;
        } finally {
            this.xf.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqy
    public boolean isConnecting() {
        this.xf.lock();
        try {
            return this.xg == 2;
        } finally {
            this.xf.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqy
    public boolean zza(zzrl zzrlVar) {
        this.xf.lock();
        try {
            if ((!isConnecting() && !isConnected()) || zzaqz()) {
                return false;
            }
            this.wZ.add(zzrlVar);
            if (this.xg == 0) {
                this.xg = 1;
            }
            this.xd = null;
            this.wX.connect();
            return true;
        } finally {
            this.xf.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqy
    public void zzaqb() {
        this.xf.lock();
        try {
            boolean zIsConnecting = isConnecting();
            this.wX.disconnect();
            this.xd = new ConnectionResult(4);
            if (zIsConnecting) {
                new Handler(this.zzajn).post(new Runnable() { // from class: com.google.android.gms.internal.zzqh.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zzqh.this.xf.lock();
                        try {
                            zzqh.this.zzarb();
                        } finally {
                            zzqh.this.xf.unlock();
                        }
                    }
                });
            } else {
                zzard();
            }
        } finally {
            this.xf.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzqy
    public void zzaqy() {
        this.wW.zzaqy();
        this.wX.zzaqy();
    }

    public boolean zzaqz() {
        return this.wX.isConnected();
    }

    @Override // com.google.android.gms.internal.zzqy
    public <A extends Api.zzb, R extends Result, T extends zzqc.zza<R, A>> T zzc(@NonNull T t) {
        if (!zze((zzqc.zza<? extends Result, ? extends Api.zzb>) t)) {
            return (T) this.wW.zzc(t);
        }
        if (!zzare()) {
            return (T) this.wX.zzc(t);
        }
        t.zzz(new Status(4, null, zzarf()));
        return t;
    }

    @Override // com.google.android.gms.internal.zzqy
    public <A extends Api.zzb, T extends zzqc.zza<? extends Result, A>> T zzd(@NonNull T t) {
        if (!zze((zzqc.zza<? extends Result, ? extends Api.zzb>) t)) {
            return (T) this.wW.zzd(t);
        }
        if (!zzare()) {
            return (T) this.wX.zzd(t);
        }
        t.zzz(new Status(4, null, zzarf()));
        return t;
    }
}
