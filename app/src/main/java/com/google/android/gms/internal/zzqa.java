package com.google.android.gms.internal;

import android.support.annotation.NonNull;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public class zzqa extends zzqd {
    private final SparseArray<zza> wq;

    private class zza implements GoogleApiClient.OnConnectionFailedListener {
        public final int wr;
        public final GoogleApiClient ws;
        public final GoogleApiClient.OnConnectionFailedListener wt;

        public zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.wr = i;
            this.ws = googleApiClient;
            this.wt = onConnectionFailedListener;
            googleApiClient.registerConnectionFailedListener(this);
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.append((CharSequence) str).append("GoogleApiClient #").print(this.wr);
            printWriter.println(":");
            this.ws.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            String strValueOf = String.valueOf(connectionResult);
            Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 27).append("beginFailureResolution for ").append(strValueOf).toString());
            zzqa.this.zzb(connectionResult, this.wr);
        }

        public void zzaql() {
            this.ws.unregisterConnectionFailedListener(this);
            this.ws.disconnect();
        }
    }

    private zzqa(zzrb zzrbVar) {
        super(zzrbVar);
        this.wq = new SparseArray<>();
        this.yY.zza("AutoManageHelper", this);
    }

    public static zzqa zza(zzqz zzqzVar) {
        zzrb zzrbVarZzc = zzc(zzqzVar);
        zzqa zzqaVar = (zzqa) zzrbVarZzc.zza("AutoManageHelper", zzqa.class);
        return zzqaVar != null ? zzqaVar : new zzqa(zzrbVarZzc);
    }

    @Override // com.google.android.gms.internal.zzra
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.wq.size()) {
                return;
            }
            this.wq.valueAt(i2).dump(str, fileDescriptor, printWriter, strArr);
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzqd, com.google.android.gms.internal.zzra
    public void onStart() {
        super.onStart();
        boolean z = this.mStarted;
        String strValueOf = String.valueOf(this.wq);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 14).append("onStart ").append(z).append(" ").append(strValueOf).toString());
        if (this.wy) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.wq.size()) {
                return;
            }
            this.wq.valueAt(i2).ws.connect();
            i = i2 + 1;
        }
    }

    @Override // com.google.android.gms.internal.zzqd, com.google.android.gms.internal.zzra
    public void onStop() {
        super.onStop();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.wq.size()) {
                return;
            }
            this.wq.valueAt(i2).ws.disconnect();
            i = i2 + 1;
        }
    }

    public void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        com.google.android.gms.common.internal.zzac.zza(this.wq.indexOfKey(i) < 0, new StringBuilder(54).append("Already managing a GoogleApiClient with id ").append(i).toString());
        Log.d("AutoManageHelper", new StringBuilder(54).append("starting AutoManage for client ").append(i).append(" ").append(this.mStarted).append(" ").append(this.wy).toString());
        this.wq.put(i, new zza(i, googleApiClient, onConnectionFailedListener));
        if (!this.mStarted || this.wy) {
            return;
        }
        String strValueOf = String.valueOf(googleApiClient);
        Log.d("AutoManageHelper", new StringBuilder(String.valueOf(strValueOf).length() + 11).append("connecting ").append(strValueOf).toString());
        googleApiClient.connect();
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zza(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zza zzaVar = this.wq.get(i);
        if (zzaVar != null) {
            zzfq(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzaVar.wt;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzqd
    protected void zzaqk() {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= this.wq.size()) {
                return;
            }
            this.wq.valueAt(i2).ws.connect();
            i = i2 + 1;
        }
    }

    public void zzfq(int i) {
        zza zzaVar = this.wq.get(i);
        this.wq.remove(i);
        if (zzaVar != null) {
            zzaVar.zzaql();
        }
    }
}
