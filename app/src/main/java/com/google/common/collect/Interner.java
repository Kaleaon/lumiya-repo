package com.google.common.collect;

import com.google.common.annotations.Beta;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
@Beta
public interface Interner<E> {
    E intern(E e);
}
