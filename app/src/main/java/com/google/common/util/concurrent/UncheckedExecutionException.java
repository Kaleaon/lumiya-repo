package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import javax.annotation.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
public class UncheckedExecutionException extends RuntimeException {
    private static final long serialVersionUID = 0;

    protected UncheckedExecutionException() {
    }

    protected UncheckedExecutionException(@Nullable String str) {
        super(str);
    }

    public UncheckedExecutionException(@Nullable String str, @Nullable Throwable th) {
        super(str, th);
    }

    public UncheckedExecutionException(@Nullable Throwable th) {
        super(th);
    }
}
