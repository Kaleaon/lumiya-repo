package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
interface LongAddable {
    void add(long j);

    void increment();

    long sum();
}
