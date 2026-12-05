package com.google.android.gms.common.api;

import com.google.android.gms.internal.zzqe;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Batch extends zzqe<BatchResult> {
    private int vo;
    private boolean vp;
    private boolean vq;
    private final PendingResult<?>[] vr;
    private final Object zzakd;

    public static final class Builder {
        private GoogleApiClient kv;
        private List<PendingResult<?>> vt = new ArrayList();

        public Builder(GoogleApiClient googleApiClient) {
            this.kv = googleApiClient;
        }

        public <R extends Result> BatchResultToken<R> add(PendingResult<R> pendingResult) {
            BatchResultToken<R> batchResultToken = new BatchResultToken<>(this.vt.size());
            this.vt.add(pendingResult);
            return batchResultToken;
        }

        public Batch build() {
            return new Batch(this.vt, this.kv);
        }
    }

    private Batch(List<PendingResult<?>> list, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        this.zzakd = new Object();
        this.vo = list.size();
        this.vr = new PendingResult[this.vo];
        if (list.isEmpty()) {
            zzc(new BatchResult(Status.vY, this.vr));
            return;
        }
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return;
            }
            PendingResult<?> pendingResult = list.get(i2);
            this.vr[i2] = pendingResult;
            pendingResult.zza(new PendingResult.zza() { // from class: com.google.android.gms.common.api.Batch.1
                @Override // com.google.android.gms.common.api.PendingResult.zza
                public void zzv(Status status) {
                    synchronized (Batch.this.zzakd) {
                        if (Batch.this.isCanceled()) {
                            return;
                        }
                        if (status.isCanceled()) {
                            Batch.this.vq = true;
                        } else if (!status.isSuccess()) {
                            Batch.this.vp = true;
                        }
                        Batch.zzb(Batch.this);
                        if (Batch.this.vo == 0) {
                            if (Batch.this.vq) {
                                Batch.super.cancel();
                            } else {
                                Batch.this.zzc(new BatchResult(Batch.this.vp ? new Status(13) : Status.vY, Batch.this.vr));
                            }
                        }
                    }
                }
            });
            i = i2 + 1;
        }
    }

    static /* synthetic */ int zzb(Batch batch) {
        int i = batch.vo;
        batch.vo = i - 1;
        return i;
    }

    @Override // com.google.android.gms.internal.zzqe, com.google.android.gms.common.api.PendingResult
    public void cancel() {
        super.cancel();
        for (PendingResult<?> pendingResult : this.vr) {
            pendingResult.cancel();
        }
    }

    @Override // com.google.android.gms.internal.zzqe
    /* JADX INFO: renamed from: createFailedResult, reason: merged with bridge method [inline-methods] */
    public BatchResult zzc(Status status) {
        return new BatchResult(status, this.vr);
    }
}
