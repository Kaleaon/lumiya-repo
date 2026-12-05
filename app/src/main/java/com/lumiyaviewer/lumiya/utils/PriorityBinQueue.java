package com.lumiyaviewer.lumiya.utils;

import com.lumiyaviewer.lumiya.Debug;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class PriorityBinQueue<T> implements BlockingQueue<T> {
    private final Map<T, Integer> allItems = new IdentityHashMap();
    private final Lock lock = new ReentrantLock();
    private final Condition notEmpty = this.lock.newCondition();
    private final int numBins;
    private final Set<T>[] queues;

    public PriorityBinQueue(int i) {
        this.numBins = i;
        this.queues = new Set[i];
        for (int i2 = 0; i2 < i; i2++) {
            this.queues[i2] = new HashSet();
        }
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
    public boolean add(T t) {
        int priority;
        this.lock.lock();
        try {
            if (t instanceof HasPriority) {
                priority = ((HasPriority) t).getPriority();
                if (priority < 0) {
                    priority = 0;
                } else if (priority > this.numBins - 1) {
                    priority = this.numBins - 1;
                }
            } else {
                Debug.Printf("Thread %s added item %s without a priority", Thread.currentThread().getName(), t.toString());
                priority = 0;
            }
            boolean zAdd = this.queues[priority].add(t);
            this.allItems.put(t, Integer.valueOf(priority));
            Debug.Printf("Thread %s added item to the queue, bin %d/%d", Thread.currentThread().getName(), Integer.valueOf(priority), Integer.valueOf(this.numBins));
            this.notEmpty.signalAll();
            return zAdd;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        boolean zAdd = false;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection
    public void clear() {
        this.lock.lock();
        for (int i = 0; i < this.numBins; i++) {
            try {
                this.queues[i].clear();
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.allItems.clear();
        this.lock.unlock();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean contains(Object obj) {
        this.lock.lock();
        try {
            return this.allItems.containsKey(obj);
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        this.lock.lock();
        boolean z = true;
        try {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    z = false;
                    break;
                }
            }
            return z;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super T> collection) {
        this.lock.lock();
        int size = 0;
        for (int i = 0; i < this.numBins; i++) {
            try {
                size += this.queues[i].size();
                collection.addAll(this.queues[i]);
                this.queues[i].clear();
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.allItems.clear();
        this.lock.unlock();
        return size;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super T> collection, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public T element() {
        T tPeek = peek();
        if (tPeek == null) {
            throw new NoSuchElementException();
        }
        return tPeek;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        this.lock.lock();
        try {
            return this.allItems.isEmpty();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException("Iterator not supported");
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(T t) {
        return add(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(T t, long j, TimeUnit timeUnit) throws InterruptedException {
        return add(t);
    }

    @Override // java.util.Queue
    public T peek() {
        T next;
        this.lock.lock();
        for (int i = 0; i < this.numBins; i++) {
            try {
                if (!this.queues[i].isEmpty() && (next = this.queues[i].iterator().next()) != null) {
                    this.lock.unlock();
                    return next;
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        return null;
    }

    @Override // java.util.Queue
    public T poll() {
        Iterator<T> it;
        T next;
        this.lock.lock();
        for (int i = 0; i < this.numBins; i++) {
            try {
                if (!this.queues[i].isEmpty() && (next = (it = this.queues[i].iterator()).next()) != null) {
                    it.remove();
                    this.allItems.remove(next);
                    this.lock.unlock();
                    return next;
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        return null;
    }

    @Override // java.util.concurrent.BlockingQueue
    public T poll(long j, TimeUnit timeUnit) throws InterruptedException {
        Iterator<T> it;
        T next = null;
        this.lock.lock();
        try {
            if (this.notEmpty.await(j, timeUnit)) {
                for (int i = 0; i < this.numBins; i++) {
                    if (!this.queues[i].isEmpty() && (next = (it = this.queues[i].iterator()).next()) != null) {
                        it.remove();
                        this.allItems.remove(next);
                        Debug.Printf("Thread %s got item with priority %d", Thread.currentThread().getName(), Integer.valueOf(i));
                        break;
                    }
                }
            }
            return next;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(T t) throws InterruptedException {
        add(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    @Override // java.util.Queue
    public T remove() {
        T tPoll = poll();
        if (tPoll == null) {
            throw new NoSuchElementException();
        }
        return tPoll;
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean remove(Object obj) {
        this.lock.lock();
        boolean zRemove = false;
        for (int i = 0; i < this.numBins; i++) {
            try {
                zRemove |= this.queues[i].remove(obj);
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.allItems.remove(obj);
        this.lock.unlock();
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        boolean zRemove = false;
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        this.lock.lock();
        boolean zRetainAll = false;
        for (int i = 0; i < this.numBins; i++) {
            try {
                zRetainAll |= this.queues[i].retainAll(collection);
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.allItems.keySet().retainAll(collection);
        this.lock.unlock();
        return zRetainAll;
    }

    @Override // java.util.Collection
    public int size() {
        this.lock.lock();
        int size = 0;
        for (int i = 0; i < this.numBins; i++) {
            try {
                size += this.queues[i].size();
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        return size;
    }

    @Override // java.util.concurrent.BlockingQueue
    public T take() throws InterruptedException {
        Iterator<T> it;
        T next;
        this.lock.lock();
        while (true) {
            for (int i = 0; i < this.numBins; i++) {
                try {
                    if (!this.queues[i].isEmpty() && (next = (it = this.queues[i].iterator()).next()) != null) {
                        it.remove();
                        this.allItems.remove(next);
                        Debug.Printf("Thread %s got item with priority %d", Thread.currentThread().getName(), Integer.valueOf(i));
                        this.lock.unlock();
                        return next;
                    }
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
            }
            Debug.Printf("Thread %s waiting on the queue", Thread.currentThread().getName());
            this.notEmpty.await();
        }
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        throw new UnsupportedOperationException();
    }

    public void updatePriority(T t) {
        int iIntValue;
        int i = 0;
        this.lock.lock();
        try {
            if (t instanceof HasPriority) {
                int priority = ((HasPriority) t).getPriority();
                if (priority >= 0) {
                    i = priority > this.numBins + (-1) ? this.numBins - 1 : priority;
                }
                Integer num = this.allItems.get(t);
                if (num != null && (iIntValue = num.intValue()) != i && this.queues[iIntValue].remove(t)) {
                    this.queues[i].add(t);
                    this.allItems.put(t, Integer.valueOf(i));
                }
            }
        } finally {
            this.lock.unlock();
        }
    }
}
