package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.support.annotation.BinderThread;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zze<T extends IInterface> {
    public static final String[] Bs = {"service_esmobile", "service_googleme"};
    private int Ba;
    private long Bb;
    private long Bc;
    private int Bd;
    private long Be;
    private final zzn Bf;
    private final Object Bg;
    private zzv Bh;
    private zzf Bi;
    private T Bj;
    private final ArrayList<AbstractC0005zze<?>> Bk;
    private zzh Bl;
    private int Bm;
    private final zzb Bn;
    private final zzc Bo;
    private final int Bp;
    private final String Bq;
    protected AtomicInteger Br;
    private final Context mContext;
    final Handler mHandler;
    private final com.google.android.gms.common.zzc xn;
    private final Looper zzajn;
    private final Object zzakd;

    private abstract class zza extends AbstractC0005zze<Boolean> {
        public final Bundle Bt;
        public final int statusCode;

        @BinderThread
        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.Bt = bundle;
        }

        protected abstract boolean zzaua();

        @Override // com.google.android.gms.common.internal.zze.AbstractC0005zze
        protected void zzaub() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.internal.zze.AbstractC0005zze
        /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
        public void zzv(Boolean bool) {
            if (bool == null) {
                zze.this.zzb(1, null);
                return;
            }
            switch (this.statusCode) {
                case 0:
                    if (zzaua()) {
                        return;
                    }
                    zze.this.zzb(1, null);
                    zzm(new ConnectionResult(8, null));
                    return;
                case 10:
                    zze.this.zzb(1, null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                default:
                    zze.this.zzb(1, null);
                    zzm(new ConnectionResult(this.statusCode, this.Bt != null ? (PendingIntent) this.Bt.getParcelable("pendingIntent") : null));
                    return;
            }
        }

        protected abstract void zzm(ConnectionResult connectionResult);
    }

    public interface zzb {
        void onConnected(@Nullable Bundle bundle);

        void onConnectionSuspended(int i);
    }

    public interface zzc {
        void onConnectionFailed(@NonNull ConnectionResult connectionResult);
    }

    final class zzd extends Handler {
        public zzd(Looper looper) {
            super(looper);
        }

        private void zza(Message message) {
            AbstractC0005zze abstractC0005zze = (AbstractC0005zze) message.obj;
            abstractC0005zze.zzaub();
            abstractC0005zze.unregister();
        }

        private boolean zzb(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 5;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (zze.this.Br.get() != message.arg1) {
                if (zzb(message)) {
                    zza(message);
                    return;
                }
                return;
            }
            if ((message.what == 1 || message.what == 5) && !zze.this.isConnecting()) {
                zza(message);
                return;
            }
            if (message.what == 3) {
                ConnectionResult connectionResult = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                zze.this.Bi.zzh(connectionResult);
                zze.this.onConnectionFailed(connectionResult);
                return;
            }
            if (message.what == 4) {
                zze.this.zzb(4, null);
                if (zze.this.Bn != null) {
                    zze.this.Bn.onConnectionSuspended(message.arg2);
                }
                zze.this.onConnectionSuspended(message.arg2);
                zze.this.zza(4, 1, (IInterface) null);
                return;
            }
            if (message.what == 2 && !zze.this.isConnected()) {
                zza(message);
            } else if (zzb(message)) {
                ((AbstractC0005zze) message.obj).zzauc();
            } else {
                Log.wtf("GmsClient", new StringBuilder(45).append("Don't know how to handle message: ").append(message.what).toString(), new Exception());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.internal.zze$zze, reason: collision with other inner class name */
    protected abstract class AbstractC0005zze<TListener> {
        private boolean Bv = false;
        private TListener mListener;

        public AbstractC0005zze(TListener tlistener) {
            this.mListener = tlistener;
        }

        public void unregister() {
            zzaud();
            synchronized (zze.this.Bk) {
                zze.this.Bk.remove(this);
            }
        }

        protected abstract void zzaub();

        public void zzauc() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.mListener;
                if (this.Bv) {
                    String strValueOf = String.valueOf(this);
                    Log.w("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 47).append("Callback proxy ").append(strValueOf).append(" being reused. This is not safe.").toString());
                }
            }
            if (tlistener != null) {
                try {
                    zzv(tlistener);
                } catch (RuntimeException e) {
                    zzaub();
                    throw e;
                }
            } else {
                zzaub();
            }
            synchronized (this) {
                this.Bv = true;
            }
            unregister();
        }

        public void zzaud() {
            synchronized (this) {
                this.mListener = null;
            }
        }

        protected abstract void zzv(TListener tlistener);
    }

    public interface zzf {
        void zzh(@NonNull ConnectionResult connectionResult);
    }

    public static final class zzg extends zzu.zza {
        private zze Bw;
        private final int Bx;

        public zzg(@NonNull zze zzeVar, int i) {
            this.Bw = zzeVar;
            this.Bx = i;
        }

        private void zzaue() {
            this.Bw = null;
        }

        @Override // com.google.android.gms.common.internal.zzu
        @BinderThread
        public void zza(int i, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
            zzac.zzb(this.Bw, "onPostInitComplete can be called only once per call to getRemoteService");
            this.Bw.zza(i, iBinder, bundle, this.Bx);
            zzaue();
        }

        @Override // com.google.android.gms.common.internal.zzu
        @BinderThread
        public void zzb(int i, @Nullable Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }
    }

    public final class zzh implements ServiceConnection {
        private final int Bx;

        public zzh(int i) {
            this.Bx = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            zzac.zzb(iBinder, "Expecting a valid IBinder");
            synchronized (zze.this.Bg) {
                zze.this.Bh = zzv.zza.zzdv(iBinder);
            }
            zze.this.zza(0, (Bundle) null, this.Bx);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zze.this.Bg) {
                zze.this.Bh = null;
            }
            zze.this.mHandler.sendMessage(zze.this.mHandler.obtainMessage(4, this.Bx, 1));
        }
    }

    protected class zzi implements zzf {
        public zzi() {
        }

        @Override // com.google.android.gms.common.internal.zze.zzf
        public void zzh(@NonNull ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                zze.this.zza((zzr) null, zze.this.zzatz());
            } else if (zze.this.Bo != null) {
                zze.this.Bo.onConnectionFailed(connectionResult);
            }
        }
    }

    protected final class zzj extends zza {
        public final IBinder By;

        @BinderThread
        public zzj(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.By = iBinder;
        }

        @Override // com.google.android.gms.common.internal.zze.zza
        protected boolean zzaua() {
            try {
                String interfaceDescriptor = this.By.getInterfaceDescriptor();
                if (!zze.this.zziy().equals(interfaceDescriptor)) {
                    String strValueOf = String.valueOf(zze.this.zziy());
                    Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 34 + String.valueOf(interfaceDescriptor).length()).append("service descriptor mismatch: ").append(strValueOf).append(" vs. ").append(interfaceDescriptor).toString());
                    return false;
                }
                IInterface iInterfaceZzh = zze.this.zzh(this.By);
                if (iInterfaceZzh == null || !zze.this.zza(2, 3, iInterfaceZzh)) {
                    return false;
                }
                Bundle bundleZzaoe = zze.this.zzaoe();
                if (zze.this.Bn != null) {
                    zze.this.Bn.onConnected(bundleZzaoe);
                }
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }

        @Override // com.google.android.gms.common.internal.zze.zza
        protected void zzm(ConnectionResult connectionResult) {
            if (zze.this.Bo != null) {
                zze.this.Bo.onConnectionFailed(connectionResult);
            }
            zze.this.onConnectionFailed(connectionResult);
        }
    }

    protected final class zzk extends zza {
        @BinderThread
        public zzk(int i, @Nullable Bundle bundle) {
            super(i, bundle);
        }

        @Override // com.google.android.gms.common.internal.zze.zza
        protected boolean zzaua() {
            zze.this.Bi.zzh(ConnectionResult.uJ);
            return true;
        }

        @Override // com.google.android.gms.common.internal.zze.zza
        protected void zzm(ConnectionResult connectionResult) {
            zze.this.Bi.zzh(connectionResult);
            zze.this.onConnectionFailed(connectionResult);
        }
    }

    protected zze(Context context, Looper looper, int i, zzb zzbVar, zzc zzcVar, String str) {
        this(context, looper, zzn.zzcf(context), com.google.android.gms.common.zzc.zzapd(), i, (zzb) zzac.zzy(zzbVar), (zzc) zzac.zzy(zzcVar), str);
    }

    protected zze(Context context, Looper looper, zzn zznVar, com.google.android.gms.common.zzc zzcVar, int i, zzb zzbVar, zzc zzcVar2, String str) {
        this.zzakd = new Object();
        this.Bg = new Object();
        this.Bk = new ArrayList<>();
        this.Bm = 1;
        this.Br = new AtomicInteger(0);
        this.mContext = (Context) zzac.zzb(context, "Context must not be null");
        this.zzajn = (Looper) zzac.zzb(looper, "Looper must not be null");
        this.Bf = (zzn) zzac.zzb(zznVar, "Supervisor must not be null");
        this.xn = (com.google.android.gms.common.zzc) zzac.zzb(zzcVar, "API availability must not be null");
        this.mHandler = new zzd(looper);
        this.Bp = i;
        this.Bn = zzbVar;
        this.Bo = zzcVar2;
        this.Bq = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(int i, int i2, T t) {
        boolean z;
        synchronized (this.zzakd) {
            if (this.Bm != i) {
                z = false;
            } else {
                zzb(i2, t);
                z = true;
            }
        }
        return z;
    }

    private void zzats() {
        if (this.Bl != null) {
            String strValueOf = String.valueOf(zzix());
            String strValueOf2 = String.valueOf(zzatq());
            Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(strValueOf2).length()).append("Calling connect() while still connected, missing disconnect() for ").append(strValueOf).append(" on ").append(strValueOf2).toString());
            this.Bf.zzb(zzix(), zzatq(), this.Bl, zzatr());
            this.Br.incrementAndGet();
        }
        this.Bl = new zzh(this.Br.get());
        if (this.Bf.zza(zzix(), zzatq(), this.Bl, zzatr())) {
            return;
        }
        String strValueOf3 = String.valueOf(zzix());
        String strValueOf4 = String.valueOf(zzatq());
        Log.e("GmsClient", new StringBuilder(String.valueOf(strValueOf3).length() + 34 + String.valueOf(strValueOf4).length()).append("unable to connect to service: ").append(strValueOf3).append(" on ").append(strValueOf4).toString());
        zza(16, (Bundle) null, this.Br.get());
    }

    private void zzatt() {
        if (this.Bl != null) {
            this.Bf.zzb(zzix(), zzatq(), this.Bl, zzatr());
            this.Bl = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(int i, T t) {
        zzac.zzbs((i == 3) == (t != null));
        synchronized (this.zzakd) {
            this.Bm = i;
            this.Bj = t;
            zzc(i, t);
            switch (i) {
                case 1:
                    zzatt();
                    break;
                case 2:
                    zzats();
                    break;
                case 3:
                    zza(t);
                    break;
            }
        }
    }

    public void disconnect() {
        this.Br.incrementAndGet();
        synchronized (this.Bk) {
            int size = this.Bk.size();
            for (int i = 0; i < size; i++) {
                this.Bk.get(i).zzaud();
            }
            this.Bk.clear();
        }
        synchronized (this.Bg) {
            this.Bh = null;
        }
        zzb(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        synchronized (this.zzakd) {
            i = this.Bm;
            t = this.Bj;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        switch (i) {
            case 1:
                printWriter.print("DISCONNECTED");
                break;
            case 2:
                printWriter.print("CONNECTING");
                break;
            case 3:
                printWriter.print("CONNECTED");
                break;
            case 4:
                printWriter.print("DISCONNECTING");
                break;
            default:
                printWriter.print("UNKNOWN");
                break;
        }
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.println("null");
        } else {
            printWriter.append((CharSequence) zziy()).append("@").println(Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.Bc > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.Bc;
            String strValueOf = String.valueOf(simpleDateFormat.format(new Date(this.Bc)));
            printWriterAppend.println(new StringBuilder(String.valueOf(strValueOf).length() + 21).append(j).append(" ").append(strValueOf).toString());
        }
        if (this.Bb > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            switch (this.Ba) {
                case 1:
                    printWriter.append("CAUSE_SERVICE_DISCONNECTED");
                    break;
                case 2:
                    printWriter.append("CAUSE_NETWORK_LOST");
                    break;
                default:
                    printWriter.append((CharSequence) String.valueOf(this.Ba));
                    break;
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.Bb;
            String strValueOf2 = String.valueOf(simpleDateFormat.format(new Date(this.Bb)));
            printWriterAppend2.println(new StringBuilder(String.valueOf(strValueOf2).length() + 21).append(j2).append(" ").append(strValueOf2).toString());
        }
        if (this.Be > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.Bd));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j3 = this.Be;
            String strValueOf3 = String.valueOf(simpleDateFormat.format(new Date(this.Be)));
            printWriterAppend3.println(new StringBuilder(String.valueOf(strValueOf3).length() + 21).append(j3).append(" ").append(strValueOf3).toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzajn;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzakd) {
            z = this.Bm == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzakd) {
            z = this.Bm == 2;
        }
        return z;
    }

    @CallSuper
    protected void onConnectionFailed(ConnectionResult connectionResult) {
        this.Bd = connectionResult.getErrorCode();
        this.Be = System.currentTimeMillis();
    }

    @CallSuper
    protected void onConnectionSuspended(int i) {
        this.Ba = i;
        this.Bb = System.currentTimeMillis();
    }

    protected void zza(int i, @Nullable Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(5, i2, -1, new zzk(i, bundle)));
    }

    @BinderThread
    protected void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, i2, -1, new zzj(i, iBinder, bundle)));
    }

    @CallSuper
    protected void zza(@NonNull T t) {
        this.Bc = System.currentTimeMillis();
    }

    public void zza(@NonNull zzf zzfVar) {
        this.Bi = (zzf) zzac.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        zzb(2, null);
    }

    public void zza(zzf zzfVar, ConnectionResult connectionResult) {
        this.Bi = (zzf) zzac.zzb(zzfVar, "Connection progress callbacks cannot be null.");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.Br.get(), connectionResult.getErrorCode(), connectionResult.getResolution()));
    }

    @WorkerThread
    public void zza(zzr zzrVar, Set<Scope> set) {
        try {
            GetServiceRequest getServiceRequestZzo = new GetServiceRequest(this.Bp).zzht(this.mContext.getPackageName()).zzo(zzagl());
            if (set != null) {
                getServiceRequestZzo.zzf(set);
            }
            if (zzahd()) {
                getServiceRequestZzo.zzd(zzatv()).zzb(zzrVar);
            } else if (zzaty()) {
                getServiceRequestZzo.zzd(getAccount());
            }
            synchronized (this.Bg) {
                try {
                    if (this.Bh != null) {
                        this.Bh.zza(new zzg(this, this.Br.get()), getServiceRequestZzo);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "service died");
            zzgl(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "Remote exception occurred", e2);
        }
    }

    protected Bundle zzagl() {
        return new Bundle();
    }

    public boolean zzahd() {
        return false;
    }

    public boolean zzahs() {
        return false;
    }

    public Intent zzaht() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public Bundle zzaoe() {
        return null;
    }

    public boolean zzapr() {
        return true;
    }

    @Nullable
    public IBinder zzaps() {
        IBinder iBinderAsBinder;
        synchronized (this.Bg) {
            iBinderAsBinder = this.Bh == null ? null : this.Bh.asBinder();
        }
        return iBinderAsBinder;
    }

    protected String zzatq() {
        return "com.google.android.gms";
    }

    @Nullable
    protected final String zzatr() {
        return this.Bq == null ? this.mContext.getClass().getName() : this.Bq;
    }

    public void zzatu() {
        int iIsGooglePlayServicesAvailable = this.xn.isGooglePlayServicesAvailable(this.mContext);
        if (iIsGooglePlayServicesAvailable == 0) {
            zza(new zzi());
            return;
        }
        zzb(1, null);
        this.Bi = new zzi();
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, this.Br.get(), iIsGooglePlayServicesAvailable));
    }

    public final Account zzatv() {
        return getAccount() != null ? getAccount() : new Account("<<default account>>", "com.google");
    }

    protected final void zzatw() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T zzatx() throws DeadObjectException {
        T t;
        synchronized (this.zzakd) {
            if (this.Bm == 4) {
                throw new DeadObjectException();
            }
            zzatw();
            zzac.zza(this.Bj != null, "Client is connected but service is null");
            t = this.Bj;
        }
        return t;
    }

    public boolean zzaty() {
        return false;
    }

    protected Set<Scope> zzatz() {
        return Collections.EMPTY_SET;
    }

    void zzc(int i, T t) {
    }

    public void zzgl(int i) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4, this.Br.get(), i));
    }

    @Nullable
    protected abstract T zzh(IBinder iBinder);

    @NonNull
    protected abstract String zzix();

    @NonNull
    protected abstract String zziy();
}
