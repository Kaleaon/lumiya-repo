package com.google.common.io;

import com.google.common.annotations.Beta;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
@Beta
public interface LineProcessor<T> {
    T getResult();

    boolean processLine(String str) throws IOException;
}
