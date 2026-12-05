package com.lumiyaviewer.lumiya.utils.reqset;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ThreadSafe
class WeakRequestSet<T> {
    private final Map<T, Set<WeakReference<Object>>> requests = new HashMap();
    private final Object lock = new Object();

    WeakRequestSet() {
    }

    boolean addRequest(@Nonnull T t, @Nonnull Object obj) {
        boolean z;
        boolean z2 = true;
        synchronized (this.lock) {
            Set<WeakReference<Object>> set = this.requests.get(t);
            if (set == null) {
                HashSet hashSet = new HashSet();
                hashSet.add(new WeakReference(obj));
                this.requests.put(t, hashSet);
            } else {
                Iterator<WeakReference<Object>> it = set.iterator();
                boolean z3 = false;
                while (it.hasNext()) {
                    WeakReference<Object> next = it.next();
                    if (next.get() == null) {
                        it.remove();
                        z = z3;
                    } else {
                        z = next.get() == obj ? true : z3;
                    }
                    z3 = z;
                }
                if (z3) {
                    z2 = false;
                } else {
                    set.add(new WeakReference<>(obj));
                }
            }
        }
        return z2;
    }

    void completeRequest(@Nonnull T t) {
        Set<WeakReference<Object>> setRemove;
        synchronized (this.lock) {
            setRemove = this.requests.remove(t);
        }
        Iterator<T> it = setRemove.iterator();
        while (it.hasNext()) {
            Object obj = ((WeakReference) it.next()).get();
            if (obj != null && (obj instanceof RequestCompleteListener)) {
                ((RequestCompleteListener) obj).onRequestComplete(t);
            }
        }
    }

    @Nullable
    T getRequest() {
        T key;
        synchronized (this.lock) {
            Iterator<Map.Entry<T, Set<WeakReference<Object>>>> it = this.requests.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<T, Set<WeakReference<Object>>> next = it.next();
                Iterator<WeakReference<Object>> it2 = next.getValue().iterator();
                while (it2.hasNext()) {
                    if (it2.next().get() == null) {
                        it2.remove();
                    }
                }
                if (next.getValue().isEmpty()) {
                    it.remove();
                } else {
                    key = next.getKey();
                }
            }
            key = null;
        }
        return key;
    }
}
