package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class BatchResult implements Result {
    private final Status fp;
    private final PendingResult<?>[] vr;

    BatchResult(Status status, PendingResult<?>[] pendingResultArr) {
        this.fp = status;
        this.vr = pendingResultArr;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.fp;
    }

    public <R extends Result> R take(BatchResultToken<R> batchResultToken) {
        zzac.zzb(batchResultToken.mId < this.vr.length, "The result token does not belong to this batch");
        return (R) this.vr[batchResultToken.mId].await(0L, TimeUnit.MILLISECONDS);
    }
}
