package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
class ComputingConcurrentHashMap<K, V> extends MapMakerInternalMap<K, V> {
    private static final long serialVersionUID = 4;
    final Function<? super K, ? extends V> computingFunction;

    /* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
    private static final class ComputationExceptionReference<K, V> implements MapMakerInternalMap.ValueReference<K, V> {
        final Throwable t;

        ComputationExceptionReference(Throwable th) {
            this.t = th;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public void clear(MapMakerInternalMap.ValueReference<K, V> valueReference) {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ValueReference<K, V> copyFor(ReferenceQueue<V> referenceQueue, V v, MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V get() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ReferenceEntry<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public boolean isComputingReference() {
            return false;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V waitForValue() throws ExecutionException {
            throw new ExecutionException(this.t);
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
    private static final class ComputedReference<K, V> implements MapMakerInternalMap.ValueReference<K, V> {
        final V value;

        ComputedReference(@Nullable V v) {
            this.value = v;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public void clear(MapMakerInternalMap.ValueReference<K, V> valueReference) {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ValueReference<K, V> copyFor(ReferenceQueue<V> referenceQueue, V v, MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V get() {
            return this.value;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ReferenceEntry<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public boolean isComputingReference() {
            return false;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V waitForValue() {
            return get();
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
    static final class ComputingSegment<K, V> extends MapMakerInternalMap.Segment<K, V> {
        ComputingSegment(MapMakerInternalMap<K, V> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0025  */
        /* JADX WARN: Code duplicated, block: B:28:0x003c  */
        V compute(K k, int i, MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry, ComputingValueReference<K, V> computingValueReference) throws Throwable {
            System.nanoTime();
            try {
                try {
                    try {
                        synchronized (referenceEntry) {
                            try {
                                V vCompute = computingValueReference.compute(k, i);
                                long jNanoTime = System.nanoTime();
                                if (vCompute != null && put(k, i, vCompute, true) != null) {
                                    enqueueNotification(k, i, vCompute, MapMaker.RemovalCause.REPLACED);
                                }
                                if (jNanoTime == 0) {
                                    System.nanoTime();
                                }
                                if (vCompute == null) {
                                    clearValue(k, i, computingValueReference);
                                }
                                return vCompute;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (0 == 0) {
                        System.nanoTime();
                    }
                    if (0 == 0) {
                        clearValue(k, i, computingValueReference);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (0 == 0) {
                    System.nanoTime();
                }
                if (0 == 0) {
                    clearValue(k, i, computingValueReference);
                }
                throw th;
            }
        }

        V getOrCompute(K k, int i, Function<? super K, ? extends V> function) throws ExecutionException {
            V liveValue;
            MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry;
            V vWaitForValue;
            boolean z;
            ComputingValueReference<K, V> computingValueReference;
            MapMakerInternalMap.ReferenceEntry<K, V> referenceEntryNewEntry;
            do {
                try {
                    MapMakerInternalMap.ReferenceEntry<K, V> entry = getEntry(k, i);
                    if (entry != null && (liveValue = getLiveValue(entry)) != null) {
                        recordRead(entry);
                        postReadCleanup();
                        return liveValue;
                    }
                    if (entry != null && entry.getValueReference().isComputingReference()) {
                        referenceEntry = entry;
                    } else {
                        lock();
                        try {
                            preWriteCleanup();
                            int i2 = this.count - 1;
                            AtomicReferenceArray<MapMakerInternalMap.ReferenceEntry<K, V>> atomicReferenceArray = this.table;
                            int length = i & (atomicReferenceArray.length() - 1);
                            MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry2 = atomicReferenceArray.get(length);
                            MapMakerInternalMap.ReferenceEntry<K, V> next = referenceEntry2;
                            while (true) {
                                if (next == null) {
                                    z = true;
                                    break;
                                }
                                K key = next.getKey();
                                if (next.getHash() == i && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                                    if (!next.getValueReference().isComputingReference()) {
                                        V v = next.getValueReference().get();
                                        if (v == null) {
                                            enqueueNotification(key, i, v, MapMaker.RemovalCause.COLLECTED);
                                        } else {
                                            if (!this.map.expires() || !this.map.isExpired(next)) {
                                                recordLockedRead(next);
                                                unlock();
                                                postWriteCleanup();
                                                postReadCleanup();
                                                return v;
                                            }
                                            enqueueNotification(key, i, v, MapMaker.RemovalCause.EXPIRED);
                                        }
                                        this.evictionQueue.remove(next);
                                        this.expirationQueue.remove(next);
                                        this.count = i2;
                                        z = true;
                                        break;
                                    }
                                    z = false;
                                    break;
                                }
                                next = next.getNext();
                            }
                            if (z) {
                                computingValueReference = new ComputingValueReference<>(function);
                                if (next != null) {
                                    next.setValueReference(computingValueReference);
                                    referenceEntryNewEntry = next;
                                } else {
                                    referenceEntryNewEntry = newEntry(k, i, referenceEntry2);
                                    referenceEntryNewEntry.setValueReference(computingValueReference);
                                    atomicReferenceArray.set(length, referenceEntryNewEntry);
                                }
                            } else {
                                computingValueReference = null;
                                referenceEntryNewEntry = next;
                            }
                            unlock();
                            postWriteCleanup();
                            if (z) {
                                V vCompute = compute(k, i, referenceEntryNewEntry, computingValueReference);
                                postReadCleanup();
                                return vCompute;
                            }
                            referenceEntry = referenceEntryNewEntry;
                        } catch (Throwable th) {
                            unlock();
                            postWriteCleanup();
                            throw th;
                        }
                    }
                    Preconditions.checkState(!Thread.holdsLock(referenceEntry), "Recursive computation");
                    vWaitForValue = referenceEntry.getValueReference().waitForValue();
                } catch (Throwable th2) {
                    postReadCleanup();
                    throw th2;
                }
            } while (vWaitForValue == null);
            recordRead(referenceEntry);
            postReadCleanup();
            return vWaitForValue;
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
    static final class ComputingSerializationProxy<K, V> extends MapMakerInternalMap.AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 4;
        final Function<? super K, ? extends V> computingFunction;

        ComputingSerializationProxy(MapMakerInternalMap.Strength strength, MapMakerInternalMap.Strength strength2, Equivalence<Object> equivalence, Equivalence<Object> equivalence2, long j, long j2, int i, int i2, MapMaker.RemovalListener<? super K, ? super V> removalListener, ConcurrentMap<K, V> concurrentMap, Function<? super K, ? extends V> function) {
            super(strength, strength2, equivalence, equivalence2, j, j2, i, i2, removalListener, concurrentMap);
            this.computingFunction = function;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).makeComputingMap(this.computingFunction);
            readEntries(objectInputStream);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }

        Object readResolve() {
            return this.delegate;
        }
    }

    /* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
    private static final class ComputingValueReference<K, V> implements MapMakerInternalMap.ValueReference<K, V> {

        @GuardedBy("this")
        volatile MapMakerInternalMap.ValueReference<K, V> computedReference = MapMakerInternalMap.unset();
        final Function<? super K, ? extends V> computingFunction;

        public ComputingValueReference(Function<? super K, ? extends V> function) {
            this.computingFunction = function;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public void clear(MapMakerInternalMap.ValueReference<K, V> valueReference) {
            setValueReference(valueReference);
        }

        V compute(K k, int i) throws ExecutionException {
            try {
                V vApply = this.computingFunction.apply(k);
                setValueReference(new ComputedReference(vApply));
                return vApply;
            } catch (Throwable th) {
                setValueReference(new ComputationExceptionReference(th));
                throw new ExecutionException(th);
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ValueReference<K, V> copyFor(ReferenceQueue<V> referenceQueue, @Nullable V v, MapMakerInternalMap.ReferenceEntry<K, V> referenceEntry) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V get() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public MapMakerInternalMap.ReferenceEntry<K, V> getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public boolean isComputingReference() {
            return true;
        }

        void setValueReference(MapMakerInternalMap.ValueReference<K, V> valueReference) {
            synchronized (this) {
                if (this.computedReference == MapMakerInternalMap.UNSET) {
                    this.computedReference = valueReference;
                    notifyAll();
                }
            }
        }

        @Override // com.google.common.collect.MapMakerInternalMap.ValueReference
        public V waitForValue() throws ExecutionException {
            boolean z = false;
            if (this.computedReference == MapMakerInternalMap.UNSET) {
                try {
                    synchronized (this) {
                        while (this.computedReference == MapMakerInternalMap.UNSET) {
                            try {
                                wait();
                            } catch (InterruptedException e) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            return this.computedReference.waitForValue();
        }
    }

    ComputingConcurrentHashMap(MapMaker mapMaker, Function<? super K, ? extends V> function) {
        super(mapMaker);
        this.computingFunction = (Function) Preconditions.checkNotNull(function);
    }

    @Override // com.google.common.collect.MapMakerInternalMap
    MapMakerInternalMap.Segment<K, V> createSegment(int i, int i2) {
        return new ComputingSegment(this, i, i2);
    }

    V getOrCompute(K k) throws ExecutionException {
        int iHash = hash(Preconditions.checkNotNull(k));
        return segmentFor(iHash).getOrCompute(k, iHash, this.computingFunction);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.MapMakerInternalMap
    public ComputingSegment<K, V> segmentFor(int i) {
        return (ComputingSegment) super.segmentFor(i);
    }

    @Override // com.google.common.collect.MapMakerInternalMap
    Object writeReplace() {
        return new ComputingSerializationProxy(this.keyStrength, this.valueStrength, this.keyEquivalence, this.valueEquivalence, this.expireAfterWriteNanos, this.expireAfterAccessNanos, this.maximumSize, this.concurrencyLevel, this.removalListener, this, this.computingFunction);
    }
}
