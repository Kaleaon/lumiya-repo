package com.google.android.gms.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqd extends zzra implements DialogInterface.OnCancelListener {
    protected boolean mStarted;
    protected final GoogleApiAvailability vP;
    private int wA;
    private final Handler wB;
    protected boolean wy;
    private ConnectionResult wz;

    private class zza implements Runnable {
        private zza() {
        }

        @Override // java.lang.Runnable
        @MainThread
        public void run() {
            if (zzqd.this.mStarted) {
                if (zzqd.this.wz.hasResolution()) {
                    zzqd.this.yY.startActivityForResult(GoogleApiActivity.zzb(zzqd.this.getActivity(), zzqd.this.wz.getResolution(), zzqd.this.wA, false), 1);
                    return;
                }
                if (zzqd.this.vP.isUserResolvableError(zzqd.this.wz.getErrorCode())) {
                    zzqd.this.vP.zza(zzqd.this.getActivity(), zzqd.this.yY, zzqd.this.wz.getErrorCode(), 2, zzqd.this);
                } else if (zzqd.this.wz.getErrorCode() != 18) {
                    zzqd.this.zza(zzqd.this.wz, zzqd.this.wA);
                } else {
                    final Dialog dialogZza = zzqd.this.vP.zza(zzqd.this.getActivity(), zzqd.this);
                    zzqd.this.vP.zza(zzqd.this.getActivity().getApplicationContext(), new zzqv.zza() { // from class: com.google.android.gms.internal.zzqd.zza.1
                        @Override // com.google.android.gms.internal.zzqv.zza
                        public void zzaqp() {
                            zzqd.this.zzaqo();
                            if (dialogZza.isShowing()) {
                                dialogZza.dismiss();
                            }
                        }
                    });
                }
            }
        }
    }

    protected zzqd(zzrb zzrbVar) {
        this(zzrbVar, GoogleApiAvailability.getInstance());
    }

    zzqd(zzrb zzrbVar, GoogleApiAvailability googleApiAvailability) {
        super(zzrbVar);
        this.wA = -1;
        this.wB = new Handler(Looper.getMainLooper());
        this.vP = googleApiAvailability;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // com.google.android.gms.internal.zzra
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean z = true;
        switch (i) {
            case 1:
                if (i2 != -1) {
                    if (i2 == 0) {
                        this.wz = new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null);
                    }
                    z = false;
                }
                if (!z) {
                    zza(this.wz, this.wA);
                } else {
                    zzaqo();
                }
                break;
            case 2:
                int iIsGooglePlayServicesAvailable = this.vP.isGooglePlayServicesAvailable(getActivity());
                z = iIsGooglePlayServicesAvailable == 0;
                if (this.wz.getErrorCode() == 18 && iIsGooglePlayServicesAvailable == 18) {
                }
                if (!z) {
                    zza(this.wz, this.wA);
                } else {
                    zzaqo();
                }
                break;
            default:
                z = false;
                if (!z) {
                    zza(this.wz, this.wA);
                } else {
                    zzaqo();
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        zza(new ConnectionResult(13, null), this.wA);
        zzaqo();
    }

    @Override // com.google.android.gms.internal.zzra
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.wy = bundle.getBoolean("resolving_error", false);
            if (this.wy) {
                this.wA = bundle.getInt("failed_client_id", -1);
                this.wz = new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"));
            }
        }
    }

    @Override // com.google.android.gms.internal.zzra
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("resolving_error", this.wy);
        if (this.wy) {
            bundle.putInt("failed_client_id", this.wA);
            bundle.putInt("failed_status", this.wz.getErrorCode());
            bundle.putParcelable("failed_resolution", this.wz.getResolution());
        }
    }

    @Override // com.google.android.gms.internal.zzra
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override // com.google.android.gms.internal.zzra
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    protected abstract void zza(ConnectionResult connectionResult, int i);

    protected abstract void zzaqk();

    protected void zzaqo() {
        this.wA = -1;
        this.wy = false;
        this.wz = null;
        zzaqk();
    }

    public void zzb(ConnectionResult connectionResult, int i) {
        if (this.wy) {
            return;
        }
        this.wy = true;
        this.wA = i;
        this.wz = connectionResult;
        this.wB.post(new zza());
    }
}
