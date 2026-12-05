package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.zzac;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class zzb<T> implements Iterator<T> {
    protected final DataBuffer<T> zH;
    protected int zI = -1;

    public zzb(DataBuffer<T> dataBuffer) {
        this.zH = (DataBuffer) zzac.zzy(dataBuffer);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.zI < this.zH.getCount() + (-1);
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException(new StringBuilder(46).append("Cannot advance the iterator beyond ").append(this.zI).toString());
        }
        DataBuffer<T> dataBuffer = this.zH;
        int i = this.zI + 1;
        this.zI = i;
        return dataBuffer.get(i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
