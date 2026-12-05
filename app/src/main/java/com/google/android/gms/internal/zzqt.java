package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzai;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class zzqt implements Handler.Callback {
    private static zzqt yu;
    private static final Object zzaok = new Object();
    private final Context mContext;
    private final Handler mHandler;
    private final GoogleApiAvailability vP;
    private long xS;
    private long xT;
    private final Set<zzpz<?>> yA;
    private final ReferenceQueue<com.google.android.gms.common.api.zzd<?>> yB;
    private final SparseArray<zza> yC;
    private zzb yD;
    private long yt;
    private int yv;
    private final AtomicInteger yw;
    private final SparseArray<zzc<?>> yx;
    private final Map<zzpz<?>, zzc<?>> yy;
    private zzqi yz;

    private final class zza extends PhantomReference<com.google.android.gms.common.api.zzd<?>> {
        private final int wf;

        public zza(com.google.android.gms.common.api.zzd zzdVar, int i, ReferenceQueue<com.google.android.gms.common.api.zzd<?>> referenceQueue) {
            super(zzdVar, referenceQueue);
            this.wf = i;
        }

        public void zzasd() {
            zzqt.this.mHandler.sendMessage(zzqt.this.mHandler.obtainMessage(2, this.wf, 2));
        }
    }

    private static final class zzb extends Thread {
        private final ReferenceQueue<com.google.android.gms.common.api.zzd<?>> yB;
        private final SparseArray<zza> yC;
        private final AtomicBoolean yF;

        public zzb(ReferenceQueue<com.google.android.gms.common.api.zzd<?>> referenceQueue, SparseArray<zza> sparseArray) {
            super("GoogleApiCleanup");
            this.yF = new AtomicBoolean();
            this.yB = referenceQueue;
            this.yC = sparseArray;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.yF.set(true);
            Process.setThreadPriority(10);
            while (this.yF.get()) {
                try {
                    zza zzaVar = (zza) this.yB.remove();
                    this.yC.remove(zzaVar.wf);
                    zzaVar.zzasd();
                } catch (InterruptedException e) {
                    this.yF.set(false);
                    return;
                } catch (Throwable th) {
                    this.yF.set(false);
                    throw th;
                }
            }
            this.yF.set(false);
        }
    }

    private class zzc<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zzqg {
        private final Api.zze vC;
        private final zzpz<O> vx;
        private boolean xR;
        private final Api.zzb yH;
        private final Queue<zzpy> yG = new LinkedList();
        private final SparseArray<zzrq> yI = new SparseArray<>();
        private final Set<zzqb> yJ = new HashSet();
        private final SparseArray<Map<zzrd.zzb<?>, zzri>> wg = new SparseArray<>();
        private ConnectionResult yK = null;

        @WorkerThread
        public zzc(com.google.android.gms.common.api.zzd<O> zzdVar) {
            this.vC = zzdVar.zza(zzqt.this.mHandler.getLooper(), this, this);
            if (this.vC instanceof zzai) {
                this.yH = ((zzai) this.vC).zzavk();
            } else {
                this.yH = this.vC;
            }
            this.vx = zzdVar.zzapx();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void connect() {
            if (this.vC.isConnected() || this.vC.isConnecting()) {
                return;
            }
            if (this.vC.zzapr() && zzqt.this.yv != 0) {
                zzqt.this.yv = zzqt.this.vP.isGooglePlayServicesAvailable(zzqt.this.mContext);
                if (zzqt.this.yv != 0) {
                    onConnectionFailed(new ConnectionResult(zzqt.this.yv, null));
                    return;
                }
            }
            this.vC.zza(zzqt.this.new zzd(this.vC, this.vx));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void resume() {
            if (this.xR) {
                connect();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void zzab(Status status) {
            Iterator<zzpy> it = this.yG.iterator();
            while (it.hasNext()) {
                it.next().zzx(status);
            }
            this.yG.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @WorkerThread
        public void zzarr() {
            if (this.xR) {
                zzash();
                zzab(zzqt.this.vP.isGooglePlayServicesAvailable(zzqt.this.mContext) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
                this.vC.disconnect();
            }
        }

        @WorkerThread
        private void zzash() {
            if (this.xR) {
                zzqt.this.mHandler.removeMessages(10, this.vx);
                zzqt.this.mHandler.removeMessages(9, this.vx);
                this.xR = false;
            }
        }

        private void zzasi() {
            zzqt.this.mHandler.removeMessages(11, this.vx);
            zzqt.this.mHandler.sendMessageDelayed(zzqt.this.mHandler.obtainMessage(11, this.vx), zzqt.this.yt);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zzasj() {
            if (!this.vC.isConnected() || this.wg.size() != 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.yI.size()) {
                    this.vC.disconnect();
                    return;
                } else {
                    if (this.yI.get(this.yI.keyAt(i2)).zzasx()) {
                        zzasi();
                        return;
                    }
                    i = i2 + 1;
                }
            }
        }

        @WorkerThread
        private void zzc(zzpy zzpyVar) {
            zzpyVar.zza(this.yI);
            try {
                zzpyVar.zzb(this.yH);
            } catch (DeadObjectException e) {
                this.vC.disconnect();
                onConnectionSuspended(1);
            }
        }

        @WorkerThread
        private void zzj(ConnectionResult connectionResult) {
            Iterator<zzqb> it = this.yJ.iterator();
            while (it.hasNext()) {
                it.next().zza(this.vx, connectionResult);
            }
            this.yJ.clear();
        }

        boolean isConnected() {
            return this.vC.isConnected();
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        @WorkerThread
        public void onConnected(@Nullable Bundle bundle) {
            zzasf();
            zzj(ConnectionResult.uJ);
            zzash();
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= this.wg.size()) {
                    zzase();
                    zzasi();
                    return;
                }
                Iterator<zzri> it = this.wg.get(this.wg.keyAt(i2)).values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().wj.zza(this.yH, new TaskCompletionSource<>());
                    } catch (DeadObjectException e) {
                        this.vC.disconnect();
                        onConnectionSuspended(1);
                    }
                }
                i = i2 + 1;
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        @WorkerThread
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            zzasf();
            zzqt.this.yv = -1;
            zzj(connectionResult);
            int iKeyAt = this.yI.keyAt(0);
            if (this.yG.isEmpty()) {
                this.yK = connectionResult;
                return;
            }
            synchronized (zzqt.zzaok) {
                if (zzqt.zzd(zzqt.this) != null && zzqt.this.yA.contains(this.vx)) {
                    zzqt.zzd(zzqt.this).zzb(connectionResult, iKeyAt);
                } else if (!zzqt.this.zzc(connectionResult, iKeyAt)) {
                    if (connectionResult.getErrorCode() == 18) {
                        this.xR = true;
                    }
                    if (this.xR) {
                        zzqt.this.mHandler.sendMessageDelayed(Message.obtain(zzqt.this.mHandler, 9, this.vx), zzqt.this.xT);
                    } else {
                        String strValueOf = String.valueOf(this.vx.zzaqj());
                        zzab(new Status(17, new StringBuilder(String.valueOf(strValueOf).length() + 38).append("API: ").append(strValueOf).append(" is not available on this device.").toString()));
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        @WorkerThread
        public void onConnectionSuspended(int i) {
            zzasf();
            this.xR = true;
            zzqt.this.mHandler.sendMessageDelayed(Message.obtain(zzqt.this.mHandler, 9, this.vx), zzqt.this.xT);
            zzqt.this.mHandler.sendMessageDelayed(Message.obtain(zzqt.this.mHandler, 10, this.vx), zzqt.this.xS);
            zzqt.this.yv = -1;
        }

        @Override // com.google.android.gms.internal.zzqg
        public void zza(ConnectionResult connectionResult, Api<?> api, int i) {
            onConnectionFailed(connectionResult);
        }

        @WorkerThread
        public void zzase() {
            while (this.vC.isConnected() && !this.yG.isEmpty()) {
                zzc(this.yG.remove());
            }
        }

        @WorkerThread
        public void zzasf() {
            this.yK = null;
        }

        ConnectionResult zzasg() {
            return this.yK;
        }

        @WorkerThread
        public void zzb(int i, @NonNull zzrd.zzb<?> zzbVar, @NonNull TaskCompletionSource<Void> taskCompletionSource) {
            Map<zzrd.zzb<?>, zzri> map = this.wg.get(i);
            if (map != null && map.get(zzbVar) != null) {
                zzb(new zzpy.zze(i, map.get(zzbVar).wk, taskCompletionSource, this.wg));
            } else {
                taskCompletionSource.setException(new com.google.android.gms.common.api.zza(Status.wa));
                Log.wtf("GoogleApiManager", "Received call to unregister a listener without a matching registration call.", new Exception());
            }
        }

        @WorkerThread
        public void zzb(int i, @NonNull zzri zzriVar, @NonNull TaskCompletionSource<Void> taskCompletionSource) {
            zzb(new zzpy.zzc(i, zzriVar, taskCompletionSource, this.wg));
        }

        @WorkerThread
        public void zzb(zzpy zzpyVar) {
            if (this.vC.isConnected()) {
                zzc(zzpyVar);
                zzasi();
                return;
            }
            this.yG.add(zzpyVar);
            if (this.yK == null || !this.yK.hasResolution()) {
                connect();
            } else {
                onConnectionFailed(this.yK);
            }
        }

        @WorkerThread
        public void zzb(zzqb zzqbVar) {
            this.yJ.add(zzqbVar);
        }

        @WorkerThread
        public void zzf(int i, boolean z) {
            Iterator<zzpy> it = this.yG.iterator();
            while (it.hasNext()) {
                zzpy next = it.next();
                if (next.wf == i && next.lN != 1 && next.cancel()) {
                    it.remove();
                }
            }
            this.yI.get(i).release();
            this.wg.delete(i);
            if (z) {
                return;
            }
            this.yI.remove(i);
            zzqt.this.yC.remove(i);
            if (this.yI.size() == 0 && this.yG.isEmpty()) {
                zzash();
                this.vC.disconnect();
                zzqt.this.yy.remove(this.vx);
                synchronized (zzqt.zzaok) {
                    zzqt.this.yA.remove(this.vx);
                }
            }
        }

        @WorkerThread
        public void zzfw(int i) {
            this.yI.put(i, new zzrq(this.vC));
        }

        @WorkerThread
        public void zzfx(final int i) {
            this.yI.get(i).zza(new zzrq.zzc() { // from class: com.google.android.gms.internal.zzqt.zzc.1
                @Override // com.google.android.gms.internal.zzrq.zzc
                public void zzask() {
                    if (zzc.this.yG.isEmpty()) {
                        zzc.this.zzf(i, false);
                    }
                }
            });
        }
    }

    private class zzd implements com.google.android.gms.common.internal.zze.zzf {
        private final Api.zze vC;
        private final zzpz<?> vx;

        public zzd(Api.zze zzeVar, zzpz<?> zzpzVar) {
            this.vC = zzeVar;
            this.vx = zzpzVar;
        }

        @Override // com.google.android.gms.common.internal.zze.zzf
        @WorkerThread
        public void zzh(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                this.vC.zza(null, Collections.emptySet());
            } else {
                ((zzc) zzqt.this.yy.get(this.vx)).onConnectionFailed(connectionResult);
            }
        }
    }

    private zzqt(Context context) {
        this(context, GoogleApiAvailability.getInstance());
    }

    private zzqt(Context context, GoogleApiAvailability googleApiAvailability) {
        this.xT = 5000L;
        this.xS = 120000L;
        this.yt = 10000L;
        this.yv = -1;
        this.yw = new AtomicInteger(1);
        this.yx = new SparseArray<>();
        this.yy = new ConcurrentHashMap(5, 0.75f, 1);
        this.yz = null;
        this.yA = new com.google.android.gms.common.util.zza();
        this.yB = new ReferenceQueue<>();
        this.yC = new SparseArray<>();
        this.mContext = context;
        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper(), this);
        this.vP = googleApiAvailability;
    }

    private int zza(com.google.android.gms.common.api.zzd<?> zzdVar) {
        int andIncrement = this.yw.getAndIncrement();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(6, andIncrement, 0, zzdVar));
        return andIncrement;
    }

    public static Pair<zzqt, Integer> zza(Context context, com.google.android.gms.common.api.zzd<?> zzdVar) {
        Pair<zzqt, Integer> pairCreate;
        synchronized (zzaok) {
            if (yu == null) {
                yu = new zzqt(context.getApplicationContext());
            }
            pairCreate = Pair.create(yu, Integer.valueOf(yu.zza(zzdVar)));
        }
        return pairCreate;
    }

    @WorkerThread
    private void zza(int i, zzrd.zzb<?> zzbVar, TaskCompletionSource<Void> taskCompletionSource) {
        this.yx.get(i).zzb(i, zzbVar, taskCompletionSource);
    }

    @WorkerThread
    private void zza(int i, zzri zzriVar, TaskCompletionSource<Void> taskCompletionSource) {
        this.yx.get(i).zzb(i, zzriVar, taskCompletionSource);
    }

    @WorkerThread
    private void zza(com.google.android.gms.common.api.zzd<?> zzdVar, int i) {
        Object objZzapx = zzdVar.zzapx();
        if (!this.yy.containsKey(objZzapx)) {
            this.yy.put((zzpz<?>) objZzapx, new zzc<>(zzdVar));
        }
        zzc<?> zzcVar = this.yy.get(objZzapx);
        zzcVar.zzfw(i);
        this.yx.put(i, zzcVar);
        zzcVar.connect();
        this.yC.put(i, new zza(zzdVar, i, this.yB));
        if (this.yD == null || !this.yD.yF.get()) {
            this.yD = new zzb(this.yB, this.yC);
            this.yD.start();
        }
    }

    @WorkerThread
    private void zza(zzpy zzpyVar) {
        this.yx.get(zzpyVar.wf).zzb(zzpyVar);
    }

    public static zzqt zzasa() {
        zzqt zzqtVar;
        synchronized (zzaok) {
            zzqtVar = yu;
        }
        return zzqtVar;
    }

    @WorkerThread
    private void zzasb() {
        for (zzc<?> zzcVar : this.yy.values()) {
            zzcVar.zzasf();
            zzcVar.connect();
        }
    }

    static /* synthetic */ zzqi zzd(zzqt zzqtVar) {
        return null;
    }

    @WorkerThread
    private void zze(int i, boolean z) {
        zzc<?> zzcVar = this.yx.get(i);
        if (zzcVar == null) {
            Log.wtf("GoogleApiManager", new StringBuilder(52).append("onRelease received for unknown instance: ").append(i).toString(), new Exception());
            return;
        }
        if (!z) {
            this.yx.delete(i);
        }
        zzcVar.zzf(i, z);
    }

    @WorkerThread
    private void zzfv(int i) {
        zzc<?> zzcVar = this.yx.get(i);
        if (zzcVar == null) {
            Log.wtf("GoogleApiManager", new StringBuilder(64).append("onCleanupLeakInternal received for unknown instance: ").append(i).toString(), new Exception());
        } else {
            this.yx.delete(i);
            zzcVar.zzfx(i);
        }
    }

    @Override // android.os.Handler.Callback
    @WorkerThread
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                zza((zzqb) message.obj);
                break;
            case 2:
                zzfv(message.arg1);
                break;
            case 3:
                zzasb();
                break;
            case 4:
                zza((zzpy) message.obj);
                break;
            case 5:
                if (this.yx.get(message.arg1) != null) {
                    this.yx.get(message.arg1).zzab(new Status(17, "Error resolution was canceled by the user."));
                }
                break;
            case 6:
                zza((com.google.android.gms.common.api.zzd<?>) message.obj, message.arg1);
                break;
            case 7:
                Pair pair = (Pair) message.obj;
                zza(message.arg1, (zzri) pair.first, (TaskCompletionSource<Void>) pair.second);
                break;
            case 8:
                zze(message.arg1, message.arg2 == 1);
                break;
            case 9:
                if (this.yy.containsKey(message.obj)) {
                    this.yy.get(message.obj).resume();
                }
                break;
            case 10:
                if (this.yy.containsKey(message.obj)) {
                    this.yy.get(message.obj).zzarr();
                }
                break;
            case 11:
                if (this.yy.containsKey(message.obj)) {
                    this.yy.get(message.obj).zzasj();
                }
                break;
            case 12:
                Pair pair2 = (Pair) message.obj;
                zza(message.arg1, (zzrd.zzb<?>) pair2.first, (TaskCompletionSource<Void>) pair2.second);
                break;
            default:
                Log.w("GoogleApiManager", new StringBuilder(31).append("Unknown message id: ").append(message.what).toString());
                return false;
        }
        return true;
    }

    public void zza(ConnectionResult connectionResult, int i) {
        if (zzc(connectionResult, i)) {
            return;
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i, 0));
    }

    public <O extends Api.ApiOptions> void zza(com.google.android.gms.common.api.zzd<O> zzdVar, int i, zzqc.zza<? extends Result, Api.zzb> zzaVar) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzpy.zzb(zzdVar.getInstanceId(), i, zzaVar)));
    }

    public <O extends Api.ApiOptions, TResult> void zza(com.google.android.gms.common.api.zzd<O> zzdVar, int i, zzro<Api.zzb, TResult> zzroVar, TaskCompletionSource<TResult> taskCompletionSource) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, new zzpy.zzd(zzdVar.getInstanceId(), i, zzroVar, taskCompletionSource)));
    }

    @WorkerThread
    public void zza(zzqb zzqbVar) {
        for (zzpz<?> zzpzVar : zzqbVar.zzaqm()) {
            zzc<?> zzcVar = this.yy.get(zzpzVar);
            if (zzcVar == null) {
                zzqbVar.cancel();
                return;
            } else if (zzcVar.isConnected()) {
                zzqbVar.zza(zzpzVar, ConnectionResult.uJ);
            } else if (zzcVar.zzasg() != null) {
                zzqbVar.zza(zzpzVar, zzcVar.zzasg());
            } else {
                zzcVar.zzb(zzqbVar);
            }
        }
    }

    public void zza(zzqi zzqiVar) {
        synchronized (zzaok) {
            if (zzqiVar == null) {
                this.yz = null;
                this.yA.clear();
            }
        }
    }

    public void zzaqk() {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3));
    }

    boolean zzc(ConnectionResult connectionResult, int i) {
        if (!connectionResult.hasResolution() && !this.vP.isUserResolvableError(connectionResult.getErrorCode())) {
            return false;
        }
        this.vP.zza(this.mContext, connectionResult, i);
        return true;
    }

    public void zzd(int i, boolean z) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(8, i, z ? 1 : 2));
    }
}
