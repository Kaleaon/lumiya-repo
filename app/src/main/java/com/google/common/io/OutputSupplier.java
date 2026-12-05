package com.google.common.io;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface OutputSupplier<T> {
    T getOutput() throws IOException;
}
