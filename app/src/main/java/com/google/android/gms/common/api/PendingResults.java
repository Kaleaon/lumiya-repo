package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzqe;
import com.google.android.gms.internal.zzrg;
import com.google.android.gms.internal.zzrm;

/* JADX INFO: loaded from: classes3.dex */
public final class PendingResults {

    private static final class zza<R extends Result> extends zzqe<R> {
        private final R vT;

        public zza(R r) {
            super(Looper.getMainLooper());
            this.vT = r;
        }

        @Override // com.google.android.gms.internal.zzqe
        protected R zzc(Status status) {
            if (status.getStatusCode() != this.vT.getStatus().getStatusCode()) {
                throw new UnsupportedOperationException("Creating failed results is not supported");
            }
            return this.vT;
        }
    }

    private static final class zzb<R extends Result> extends zzqe<R> {
        private final R vU;

        public zzb(GoogleApiClient googleApiClient, R r) {
            super(googleApiClient);
            this.vU = r;
        }

        @Override // com.google.android.gms.internal.zzqe
        protected R zzc(Status status) {
            return this.vU;
        }
    }

    private static final class zzc<R extends Result> extends zzqe<R> {
        public zzc(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzqe
        protected R zzc(Status status) {
            throw new UnsupportedOperationException("Creating failed results is not supported");
        }
    }

    private PendingResults() {
    }

    public static PendingResult<Status> canceledPendingResult() {
        zzrm zzrmVar = new zzrm(Looper.getMainLooper());
        zzrmVar.cancel();
        return zzrmVar;
    }

    public static <R extends Result> PendingResult<R> canceledPendingResult(R r) {
        zzac.zzb(r, "Result must not be null");
        zzac.zzb(r.getStatus().getStatusCode() == 16, "Status code must be CommonStatusCodes.CANCELED");
        zza zzaVar = new zza(r);
        zzaVar.cancel();
        return zzaVar;
    }

    public static <R extends Result> OptionalPendingResult<R> immediatePendingResult(R r) {
        zzac.zzb(r, "Result must not be null");
        zzc zzcVar = new zzc(null);
        zzcVar.zzc(r);
        return new zzrg(zzcVar);
    }

    public static PendingResult<Status> immediatePendingResult(Status status) {
        zzac.zzb(status, "Result must not be null");
        zzrm zzrmVar = new zzrm(Looper.getMainLooper());
        zzrmVar.zzc(status);
        return zzrmVar;
    }

    public static <R extends Result> PendingResult<R> zza(R r, GoogleApiClient googleApiClient) {
        zzac.zzb(r, "Result must not be null");
        zzac.zzb(!r.getStatus().isSuccess(), "Status code must not be SUCCESS");
        zzb zzbVar = new zzb(googleApiClient, r);
        zzbVar.zzc(r);
        return zzbVar;
    }

    public static PendingResult<Status> zza(Status status, GoogleApiClient googleApiClient) {
        zzac.zzb(status, "Result must not be null");
        zzrm zzrmVar = new zzrm(googleApiClient);
        zzrmVar.zzc(status);
        return zzrmVar;
    }

    public static <R extends Result> OptionalPendingResult<R> zzb(R r, GoogleApiClient googleApiClient) {
        zzac.zzb(r, "Result must not be null");
        zzc zzcVar = new zzc(googleApiClient);
        zzcVar.zzc(r);
        return new zzrg(zzcVar);
    }
}
