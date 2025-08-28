package com.google.common.cache;

import com.google.common.base.j0;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.J1;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.l1;
import com.google.common.util.concurrent.x1;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;

class LocalCache.Segment extends ReentrantLock {
    final Queue accessQueue;
    volatile int count;
    final ReferenceQueue keyReferenceQueue;
    final k0 map;
    final long maxSegmentWeight;
    int modCount;
    final AtomicInteger readCount;
    final Queue recencyQueue;
    final b statsCounter;
    volatile AtomicReferenceArray table;
    int threshold;
    long totalWeight;
    final ReferenceQueue valueReferenceQueue;
    final Queue writeQueue;

    public LocalCache.Segment(k0 k00, int v, long v1, b b0) {
        super();
        this.readCount = new AtomicInteger();
        this.map = k00;
        this.maxSegmentWeight = v1;
        this.statsCounter = (b)j0.checkNotNull(b0);
        this.initTable(this.newEntryArray(v));
        ReferenceQueue referenceQueue0 = null;
        this.keyReferenceQueue = k00.h == LocalCache.Strength.STRONG ? new ReferenceQueue() : null;
        if(k00.i != LocalCache.Strength.STRONG) {
            referenceQueue0 = new ReferenceQueue();
        }
        this.valueReferenceQueue = referenceQueue0;
        ConcurrentLinkedQueue concurrentLinkedQueue0 = k00.c() || k00.b() ? new ConcurrentLinkedQueue() : k0.z;
        this.recencyQueue = concurrentLinkedQueue0;
        i0 i00 = k00.d() ? new i0() : k0.z;
        this.writeQueue = i00;
        F f0 = k00.c() || k00.b() ? new F() : k0.z;
        this.accessQueue = f0;
    }

    public void cleanUp() {
        this.runLockedCleanup(this.map.q.read());
        this.runUnlockedCleanup();
    }

    public void clear() {
        if(this.count != 0) {
            this.lock();
            try {
                this.preWriteCleanup(this.map.q.read());
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                for(int v = 0; v < atomicReferenceArray0.length(); ++v) {
                    for(p0 p00 = (p0)atomicReferenceArray0.get(v); p00 != null; p00 = p00.getNext()) {
                        if(p00.getValueReference().isActive()) {
                            Object object0 = p00.getKey();
                            Object object1 = p00.getValueReference().get();
                            this.enqueueNotification(object0, p00.getHash(), object1, p00.getValueReference().getWeight(), (object0 == null || object1 == null ? RemovalCause.COLLECTED : RemovalCause.EXPLICIT));
                        }
                    }
                }
                for(int v1 = 0; v1 < atomicReferenceArray0.length(); ++v1) {
                    atomicReferenceArray0.set(v1, null);
                }
                this.clearReferenceQueues();
                this.writeQueue.clear();
                this.accessQueue.clear();
                this.readCount.set(0);
                ++this.modCount;
                this.count = 0;
            }
            catch(Throwable throwable0) {
                this.unlock();
                this.postWriteCleanup();
                throw throwable0;
            }
            this.unlock();
            this.postWriteCleanup();
        }
    }

    public void clearKeyReferenceQueue() {
        while(this.keyReferenceQueue.poll() != null) {
        }
    }

    public void clearReferenceQueues() {
        LocalCache.Strength localCache$Strength0 = LocalCache.Strength.STRONG;
        if(this.map.h != localCache$Strength0) {
            this.clearKeyReferenceQueue();
        }
        if(this.map.i != localCache$Strength0) {
            this.clearValueReferenceQueue();
        }
    }

    public void clearValueReferenceQueue() {
        while(this.valueReferenceQueue.poll() != null) {
        }
    }

    public boolean containsKey(Object object0, int v) {
        boolean z = false;
        if(this.count != 0) {
            try {
                p0 p00 = this.getLiveEntry(object0, v, this.map.q.read());
                if(p00 != null) {
                    if(p00.getValueReference().get() != null) {
                        z = true;
                    }
                    goto label_10;
                }
                goto label_12;
            }
            catch(Throwable throwable0) {
                this.postReadCleanup();
                throw throwable0;
            }
        label_10:
            this.postReadCleanup();
            return z;
        label_12:
            this.postReadCleanup();
            return false;
        }
        this.postReadCleanup();
        return false;
    }

    public boolean containsValue(Object object0) {
        int v2;
        if(this.count != 0) {
            try {
                long v = this.map.q.read();
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length();
                v2 = 0;
            alab1:
                while(true) {
                    if(v2 >= v1) {
                        goto label_19;
                    }
                    for(p0 p00 = (p0)atomicReferenceArray0.get(v2); true; p00 = p00.getNext()) {
                        if(p00 == null) {
                            ++v2;
                            break;
                        }
                        Object object1 = this.getLiveValue(p00, v);
                        if(object1 != null && this.map.g.equivalent(object0, object1)) {
                            break alab1;
                        }
                    }
                }
            }
            catch(Throwable throwable0) {
                this.postReadCleanup();
                throw throwable0;
            }
            this.postReadCleanup();
            return true;
        }
    label_19:
        this.postReadCleanup();
        return false;
    }

    public p0 copyEntry(p0 p00, p0 p01) {
        if(p00.getKey() == null) {
            return null;
        }
        X x0 = p00.getValueReference();
        Object object0 = x0.get();
        if(object0 == null && x0.isActive()) {
            return null;
        }
        p0 p02 = this.map.r.copyEntry(this, p00, p01);
        p02.setValueReference(x0.copyFor(this.valueReferenceQueue, object0, p02));
        return p02;
    }

    public void drainKeyReferenceQueue() {
        int v = 0;
        do {
            Reference reference0 = this.keyReferenceQueue.poll();
            if(reference0 == null) {
                break;
            }
            this.map.getClass();
            int v1 = ((p0)reference0).getHash();
            this.map.j(v1).reclaimKey(((p0)reference0), v1);
            ++v;
        }
        while(v != 16);
    }

    public void drainRecencyQueue() {
        p0 p00;
        while((p00 = (p0)this.recencyQueue.poll()) != null) {
            if(this.accessQueue.contains(p00)) {
                this.accessQueue.add(p00);
            }
        }
    }

    public void drainReferenceQueues() {
        LocalCache.Strength localCache$Strength0 = LocalCache.Strength.STRONG;
        if(this.map.h != localCache$Strength0) {
            this.drainKeyReferenceQueue();
        }
        if(this.map.i != localCache$Strength0) {
            this.drainValueReferenceQueue();
        }
    }

    public void drainValueReferenceQueue() {
        int v = 0;
        do {
            Reference reference0 = this.valueReferenceQueue.poll();
            if(reference0 == null) {
                break;
            }
            this.map.getClass();
            p0 p00 = ((X)reference0).getEntry();
            int v1 = p00.getHash();
            this.map.j(v1).reclaimValue(p00.getKey(), v1, ((X)reference0));
            ++v;
        }
        while(v != 16);
    }

    public void enqueueNotification(Object object0, int v, Object object1, int v1, RemovalCause removalCause0) {
        this.totalWeight -= (long)v1;
        if(removalCause0.wasEvicted()) {
            this.statsCounter.recordEviction();
        }
        if(this.map.o != k0.z) {
            RemovalNotification removalNotification0 = RemovalNotification.create(object0, object1, removalCause0);
            this.map.o.offer(removalNotification0);
        }
    }

    public void evictEntries(p0 p00) {
        if(!this.map.b()) {
            return;
        }
        this.drainRecencyQueue();
        if(((long)p00.getValueReference().getWeight()) > this.maxSegmentWeight && !this.removeEntry(p00, p00.getHash(), RemovalCause.SIZE)) {
            throw new AssertionError();
        }
        while(this.totalWeight > this.maxSegmentWeight) {
            p0 p01 = this.getNextEvictable();
            if(!this.removeEntry(p01, p01.getHash(), RemovalCause.SIZE)) {
                throw new AssertionError();
            }
            if(false) {
                break;
            }
        }
    }

    public void expand() {
        AtomicReferenceArray atomicReferenceArray0 = this.table;
        int v = atomicReferenceArray0.length();
        if(v >= 0x40000000) {
            return;
        }
        int v1 = this.count;
        AtomicReferenceArray atomicReferenceArray1 = this.newEntryArray(v << 1);
        this.threshold = atomicReferenceArray1.length() * 3 / 4;
        int v2 = atomicReferenceArray1.length();
        for(int v3 = 0; v3 < v; ++v3) {
            p0 p00 = (p0)atomicReferenceArray0.get(v3);
            if(p00 != null) {
                p0 p01 = p00.getNext();
                int v4 = p00.getHash() & v2 - 1;
                if(p01 == null) {
                    atomicReferenceArray1.set(v4, p00);
                }
                else {
                    p0 p02 = p00;
                    while(p01 != null) {
                        int v5 = p01.getHash() & v2 - 1;
                        if(v5 != v4) {
                            p02 = p01;
                            v4 = v5;
                        }
                        p01 = p01.getNext();
                    }
                    atomicReferenceArray1.set(v4, p02);
                    while(p00 != p02) {
                        int v6 = p00.getHash() & v2 - 1;
                        p0 p03 = this.copyEntry(p00, ((p0)atomicReferenceArray1.get(v6)));
                        if(p03 == null) {
                            this.removeCollectedEntry(p00);
                            --v1;
                        }
                        else {
                            atomicReferenceArray1.set(v6, p03);
                        }
                        p00 = p00.getNext();
                    }
                }
            }
        }
        this.table = atomicReferenceArray1;
        this.count = v1;
    }

    public void expireEntries(long v) {
        this.drainRecencyQueue();
        while(true) {
            p0 p00 = (p0)this.writeQueue.peek();
            if(p00 == null || !this.map.h(p00, v)) {
                break;
            }
            if(!this.removeEntry(p00, p00.getHash(), RemovalCause.EXPIRED)) {
                throw new AssertionError();
            }
        }
        while(true) {
            p0 p01 = (p0)this.accessQueue.peek();
            if(p01 == null || !this.map.h(p01, v)) {
                break;
            }
            if(!this.removeEntry(p01, p01.getHash(), RemovalCause.EXPIRED)) {
                throw new AssertionError();
            }
        }
    }

    public Object get(Object object0, int v) {
        Object object2;
        if(this.count != 0) {
            try {
                long v1 = this.map.q.read();
                p0 p00 = this.getLiveEntry(object0, v, v1);
                if(p00 != null) {
                    Object object1 = p00.getValueReference().get();
                    if(object1 != null) {
                        this.recordRead(p00, v1);
                        object2 = this.scheduleRefresh(p00, p00.getKey(), v, object1, v1, this.map.t);
                        goto label_8;
                    }
                    goto label_10;
                }
                goto label_15;
            }
            catch(Throwable throwable0) {
                this.postReadCleanup();
                throw throwable0;
            }
        label_8:
            this.postReadCleanup();
            return object2;
            try {
            label_10:
                this.tryDrainReferenceQueues();
                goto label_17;
            }
            catch(Throwable throwable0) {
                this.postReadCleanup();
                throw throwable0;
            }
        label_15:
            this.postReadCleanup();
            return null;
        }
    label_17:
        this.postReadCleanup();
        return null;
    }

    public Object get(Object object0, int v, v v1) {
        Object object4;
        Object object3;
        Object object2;
        Object object1;
        long v2;
        p0 p00;
        j0.checkNotNull(object0);
        j0.checkNotNull(v1);
        try {
            if(this.count != 0) {
                p00 = this.getEntry(object0, v);
                if(p00 != null) {
                    v2 = this.map.q.read();
                    object1 = this.getLiveValue(p00, v2);
                    if(object1 != null) {
                        goto label_13;
                    }
                    X x0 = p00.getValueReference();
                    if(x0.isLoading()) {
                        object2 = this.waitForLoadingValue(p00, object0, x0);
                        goto label_11;
                    }
                }
            }
            goto label_18;
        }
        catch(ExecutionException executionException0) {
            goto label_21;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
    label_11:
        this.postReadCleanup();
        return object2;
        try {
        label_13:
            this.recordRead(p00, v2);
            this.statsCounter.recordHits(1);
            object3 = this.scheduleRefresh(p00, object0, v, object1, v2, v1);
        }
        catch(ExecutionException executionException0) {
            goto label_21;
        }
        catch(Throwable throwable0) {
            goto label_28;
        }
        this.postReadCleanup();
        return object3;
        try {
            try {
            label_18:
                object4 = this.lockedGetOrLoad(object0, v, v1);
            }
            catch(ExecutionException executionException0) {
            label_21:
                Throwable throwable1 = executionException0.getCause();
                if(throwable1 instanceof Error) {
                    throw new ExecutionError(((Error)throwable1));
                }
                if(!(throwable1 instanceof RuntimeException)) {
                    throw executionException0;
                }
                throw new UncheckedExecutionException(throwable1);
            }
        }
        catch(Throwable throwable0) {
        label_28:
            this.postReadCleanup();
            throw throwable0;
        }
        this.postReadCleanup();
        return object4;
    }

    public Object getAndRecordStats(Object object0, int v, M m0, l1 l10) {
        try {
            Object object1 = null;
            object1 = J1.getUninterruptibly(l10);
            if(object1 == null) {
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + object0 + ".");
            }
            long v1 = m0.elapsedNanos();
            this.statsCounter.recordLoadSuccess(v1);
            this.storeLoadedValue(object0, v, m0, object1);
            return object1;
        }
        catch(Throwable throwable0) {
            if(object1 == null) {
                long v2 = m0.elapsedNanos();
                this.statsCounter.recordLoadException(v2);
                this.removeLoadingValue(object0, v, m0);
            }
            throw throwable0;
        }
    }

    public p0 getEntry(Object object0, int v) {
        for(p0 p00 = this.getFirst(v); p00 != null; p00 = p00.getNext()) {
            if(p00.getHash() == v) {
                Object object1 = p00.getKey();
                if(object1 == null) {
                    this.tryDrainReferenceQueues();
                }
                else if(this.map.f.equivalent(object0, object1)) {
                    return p00;
                }
            }
        }
        return null;
    }

    public p0 getFirst(int v) {
        return (p0)this.table.get(v & this.table.length() - 1);
    }

    public p0 getLiveEntry(Object object0, int v, long v1) {
        p0 p00 = this.getEntry(object0, v);
        if(p00 == null) {
            return null;
        }
        if(this.map.h(p00, v1)) {
            this.tryExpireEntries(v1);
            return null;
        }
        return p00;
    }

    public Object getLiveValue(p0 p00, long v) {
        if(p00.getKey() == null) {
            this.tryDrainReferenceQueues();
            return null;
        }
        Object object0 = p00.getValueReference().get();
        if(object0 == null) {
            this.tryDrainReferenceQueues();
            return null;
        }
        if(this.map.h(p00, v)) {
            this.tryExpireEntries(v);
            return null;
        }
        return object0;
    }

    public p0 getNextEvictable() {
        for(Object object0: this.accessQueue) {
            p0 p00 = (p0)object0;
            if(p00.getValueReference().getWeight() > 0) {
                return p00;
            }
            if(false) {
                break;
            }
        }
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray atomicReferenceArray0) {
        int v = atomicReferenceArray0.length() * 3 / 4;
        this.threshold = v;
        if(this.map.k == CacheBuilder.OneWeigher.INSTANCE && ((long)v) == this.maxSegmentWeight) {
            this.threshold = v + 1;
        }
        this.table = atomicReferenceArray0;
    }

    public M insertLoadingValueReference(Object object0, int v, boolean z) {
        M m1;
        M m0;
        p0 p00;
        int v2;
        AtomicReferenceArray atomicReferenceArray0;
        this.lock();
        try {
            long v1 = this.map.q.read();
            this.preWriteCleanup(v1);
            atomicReferenceArray0 = this.table;
            v2 = atomicReferenceArray0.length() - 1 & v;
            p00 = (p0)atomicReferenceArray0.get(v2);
            p0 p01 = p00;
            while(true) {
                if(p01 == null) {
                    goto label_23;
                }
                Object object1 = p01.getKey();
                if(p01.getHash() != v || object1 == null || !this.map.f.equivalent(object0, object1)) {
                    p01 = p01.getNext();
                    continue;
                }
                X x0 = p01.getValueReference();
                if(!x0.isLoading() && (!z || v1 - p01.getWriteTime() >= this.map.n)) {
                    ++this.modCount;
                    m0 = new M(x0);
                    p01.setValueReference(m0);
                    break;
                }
                goto label_20;
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return m0;
    label_20:
        this.unlock();
        this.postWriteCleanup();
        return null;
        try {
        label_23:
            ++this.modCount;
            m1 = new M();
            p0 p02 = this.newEntry(object0, v, p00);
            p02.setValueReference(m1);
            atomicReferenceArray0.set(v2, p02);
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return m1;
    }

    public l1 loadAsync(Object object0, int v, M m0, v v1) {
        l1 l10 = m0.loadFuture(object0, v1);
        l10.addListener(new O(this, object0, v, m0, l10), x1.directExecutor());
        return l10;
    }

    public Object loadSync(Object object0, int v, M m0, v v1) {
        return this.getAndRecordStats(object0, v, m0, m0.loadFuture(object0, v1));
    }

    public Object lockedGetOrLoad(Object object0, int v, v v1) {
        Object object4;
        boolean z;
        Object object3;
        X x1;
        M m0;
        X x0;
        p0 p00;
        Object object1;
        int v4;
        AtomicReferenceArray atomicReferenceArray0;
        this.lock();
        try {
            long v2 = this.map.q.read();
            this.preWriteCleanup(v2);
            int v3 = this.count - 1;
            atomicReferenceArray0 = this.table;
            v4 = v & atomicReferenceArray0.length() - 1;
            object1 = atomicReferenceArray0.get(v4);
            p00 = (p0)object1;
            while(true) {
                x0 = null;
                m0 = null;
                if(p00 != null) {
                    Object object2 = p00.getKey();
                    if(p00.getHash() == v && object2 != null && this.map.f.equivalent(object0, object2)) {
                        x1 = p00.getValueReference();
                        if(x1.isLoading()) {
                            z = false;
                            x0 = x1;
                            goto label_37;
                        }
                        else {
                            object3 = x1.get();
                            if(object3 == null) {
                                this.enqueueNotification(object2, v, null, x1.getWeight(), RemovalCause.COLLECTED);
                                goto label_21;
                            }
                            else {
                                if(this.map.h(p00, v2)) {
                                    this.enqueueNotification(object2, v, object3, x1.getWeight(), RemovalCause.EXPIRED);
                                label_21:
                                    this.writeQueue.remove(p00);
                                    this.accessQueue.remove(p00);
                                    this.count = v3;
                                    z = true;
                                    x0 = x1;
                                    goto label_37;
                                }
                                this.recordLockedRead(p00, v2);
                                this.statsCounter.recordHits(1);
                                break;
                            }
                        }
                        x0 = x1;
                        goto label_37;
                    }
                    p00 = p00.getNext();
                    continue;
                }
                goto label_37;
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return object3;
        try {
            z = false;
            x0 = x1;
        label_37:
            if(z) {
                m0 = new M();
                if(p00 == null) {
                    p00 = this.newEntry(object0, v, ((p0)object1));
                    p00.setValueReference(m0);
                    atomicReferenceArray0.set(v4, p00);
                }
                else {
                    p00.setValueReference(m0);
                }
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        if(z) {
            try {
                __monitor_enter(p00);
            }
            catch(Throwable throwable1) {
                this.statsCounter.recordMisses(1);
                throw throwable1;
            }
            try {
                object4 = this.loadSync(object0, v, m0, v1);
                goto label_59;
            }
            catch(Throwable throwable2) {
                try {
                    __monitor_exit(p00);
                    throw throwable2;
                label_59:
                    __monitor_exit(p00);
                    goto label_64;
                }
                catch(Throwable throwable1) {
                }
            }
            this.statsCounter.recordMisses(1);
            throw throwable1;
        label_64:
            this.statsCounter.recordMisses(1);
            return object4;
        }
        return this.waitForLoadingValue(p00, object0, x0);
    }

    public p0 newEntry(Object object0, int v, p0 p00) {
        Object object1 = j0.checkNotNull(object0);
        return this.map.r.newEntry(this, object1, v, p00);
    }

    public AtomicReferenceArray newEntryArray(int v) {
        return new AtomicReferenceArray(v);
    }

    public void postReadCleanup() {
        if((this.readCount.incrementAndGet() & 0x3F) == 0) {
            this.cleanUp();
        }
    }

    public void postWriteCleanup() {
        this.runUnlockedCleanup();
    }

    public void preWriteCleanup(long v) {
        this.runLockedCleanup(v);
    }

    public Object put(Object object0, int v, Object object1, boolean z) {
        int v3;
        Object object3;
        p0 p00;
        int v2;
        AtomicReferenceArray atomicReferenceArray0;
        long v1;
        this.lock();
        try {
            v1 = this.map.q.read();
            this.preWriteCleanup(v1);
            if(this.count + 1 > this.threshold) {
                this.expand();
            }
            atomicReferenceArray0 = this.table;
            v2 = v & atomicReferenceArray0.length() - 1;
            p00 = (p0)atomicReferenceArray0.get(v2);
            p0 p01 = p00;
            while(true) {
                if(p01 == null) {
                    goto label_38;
                }
                Object object2 = p01.getKey();
                if(p01.getHash() == v && object2 != null && this.map.f.equivalent(object0, object2)) {
                    X x0 = p01.getValueReference();
                    object3 = x0.get();
                    if(object3 == null) {
                        ++this.modCount;
                        if(x0.isActive()) {
                            this.enqueueNotification(object0, v, null, x0.getWeight(), RemovalCause.COLLECTED);
                            this.setValue(p01, object0, object1, v1);
                            v3 = this.count;
                        }
                        else {
                            this.setValue(p01, object0, object1, v1);
                            v3 = this.count + 1;
                        }
                        this.count = v3;
                        this.evictEntries(p01);
                        goto label_49;
                    }
                    if(z) {
                        this.recordLockedRead(p01, v1);
                    }
                    else {
                        ++this.modCount;
                        this.enqueueNotification(object0, v, object3, x0.getWeight(), RemovalCause.REPLACED);
                        this.setValue(p01, object0, object1, v1);
                        this.evictEntries(p01);
                    }
                    break;
                }
                p01 = p01.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return object3;
        try {
        label_38:
            ++this.modCount;
            p0 p02 = this.newEntry(object0, v, p00);
            this.setValue(p02, object0, object1, v1);
            atomicReferenceArray0.set(v2, p02);
            ++this.count;
            this.evictEntries(p02);
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
    label_49:
        this.unlock();
        this.postWriteCleanup();
        return null;
    }

    public boolean reclaimKey(p0 p00, int v) {
        this.lock();
        try {
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v1 = atomicReferenceArray0.length() - 1 & v;
            Object object0 = atomicReferenceArray0.get(v1);
            p0 p01 = (p0)object0;
            while(true) {
                if(p01 == null) {
                    goto label_22;
                }
                if(p01 == p00) {
                    ++this.modCount;
                    p0 p02 = this.removeValueFromChain(((p0)object0), p01, p01.getKey(), v, p01.getValueReference().get(), p01.getValueReference(), RemovalCause.COLLECTED);
                    int v2 = this.count - 1;
                    atomicReferenceArray0.set(v1, p02);
                    this.count = v2;
                    break;
                }
                p01 = p01.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return true;
    label_22:
        this.unlock();
        this.postWriteCleanup();
        return false;
    }

    public boolean reclaimValue(Object object0, int v, X x0) {
        this.lock();
        try {
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v1 = atomicReferenceArray0.length() - 1 & v;
            Object object1 = atomicReferenceArray0.get(v1);
            p0 p00 = (p0)object1;
            while(true) {
                if(p00 == null) {
                    goto label_30;
                }
                Object object2 = p00.getKey();
                if(p00.getHash() != v || object2 == null || !this.map.f.equivalent(object0, object2)) {
                    p00 = p00.getNext();
                    continue;
                }
                if(p00.getValueReference() == x0) {
                    ++this.modCount;
                    p0 p01 = this.removeValueFromChain(((p0)object1), p00, object2, v, x0.get(), x0, RemovalCause.COLLECTED);
                    int v2 = this.count - 1;
                    atomicReferenceArray0.set(v1, p01);
                    this.count = v2;
                    break;
                }
                goto label_26;
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            if(!this.isHeldByCurrentThread()) {
                this.postWriteCleanup();
            }
            throw throwable0;
        }
        this.unlock();
        if(!this.isHeldByCurrentThread()) {
            this.postWriteCleanup();
        }
        return true;
    label_26:
        this.unlock();
        if(!this.isHeldByCurrentThread()) {
            this.postWriteCleanup();
        }
        return false;
    label_30:
        this.unlock();
        if(!this.isHeldByCurrentThread()) {
            this.postWriteCleanup();
        }
        return false;
    }

    public void recordLockedRead(p0 p00, long v) {
        if(this.map.c()) {
            p00.setAccessTime(v);
        }
        this.accessQueue.add(p00);
    }

    public void recordRead(p0 p00, long v) {
        if(this.map.c()) {
            p00.setAccessTime(v);
        }
        this.recencyQueue.add(p00);
    }

    public void recordWrite(p0 p00, int v, long v1) {
        this.drainRecencyQueue();
        this.totalWeight += (long)v;
        if(this.map.c()) {
            p00.setAccessTime(v1);
        }
        if(this.map.d() || this.map.n > 0L) {
            p00.setWriteTime(v1);
        }
        this.accessQueue.add(p00);
        this.writeQueue.add(p00);
    }

    public Object refresh(Object object0, int v, v v1, boolean z) {
        M m0 = this.insertLoadingValueReference(object0, v, z);
        if(m0 == null) {
            return null;
        }
        l1 l10 = this.loadAsync(object0, v, m0, v1);
        if(l10.isDone()) {
            try {
                return J1.getUninterruptibly(l10);
            }
            catch(Throwable unused_ex) {
            }
        }
        return null;
    }

    public Object remove(Object object0, int v) {
        RemovalCause removalCause0;
        Object object3;
        p0 p00;
        this.lock();
        try {
            this.preWriteCleanup(this.map.q.read());
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v1 = atomicReferenceArray0.length() - 1 & v;
            Object object1 = atomicReferenceArray0.get(v1);
            p00 = (p0)object1;
            while(true) {
            label_6:
                if(p00 == null) {
                    goto label_30;
                }
                Object object2 = p00.getKey();
                if(p00.getHash() == v && object2 != null && this.map.f.equivalent(object0, object2)) {
                    X x0 = p00.getValueReference();
                    object3 = x0.get();
                    if(object3 == null) {
                        if(!x0.isActive()) {
                            goto label_30;
                        }
                        removalCause0 = RemovalCause.COLLECTED;
                    }
                    else {
                        removalCause0 = RemovalCause.EXPLICIT;
                    }
                    ++this.modCount;
                    p0 p01 = this.removeValueFromChain(((p0)object1), p00, object2, v, object3, x0, removalCause0);
                    int v2 = this.count - 1;
                    atomicReferenceArray0.set(v1, p01);
                    this.count = v2;
                    break;
                }
                p00 = p00.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return object3;
        try {
            p00 = p00.getNext();
            goto label_6;
        }
        catch(Throwable throwable0) {
        }
        this.unlock();
        this.postWriteCleanup();
        throw throwable0;
    label_30:
        this.unlock();
        this.postWriteCleanup();
        return null;
    }

    public boolean remove(Object object0, int v, Object object1) {
        RemovalCause removalCause0;
        p0 p00;
        boolean z;
        this.lock();
        try {
            this.preWriteCleanup(this.map.q.read());
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            z = true;
            int v1 = atomicReferenceArray0.length() - 1 & v;
            Object object2 = atomicReferenceArray0.get(v1);
            p00 = (p0)object2;
            while(true) {
            label_7:
                if(p00 == null) {
                    goto label_33;
                }
                Object object3 = p00.getKey();
                if(p00.getHash() == v && object3 != null && this.map.f.equivalent(object0, object3)) {
                    X x0 = p00.getValueReference();
                    Object object4 = x0.get();
                    if(this.map.g.equivalent(object1, object4)) {
                        removalCause0 = RemovalCause.EXPLICIT;
                    }
                    else {
                        if(object4 != null || !x0.isActive()) {
                            goto label_33;
                        }
                        removalCause0 = RemovalCause.COLLECTED;
                    }
                    ++this.modCount;
                    p0 p01 = this.removeValueFromChain(((p0)object2), p00, object3, v, object4, x0, removalCause0);
                    int v2 = this.count - 1;
                    atomicReferenceArray0.set(v1, p01);
                    this.count = v2;
                    if(removalCause0 != RemovalCause.EXPLICIT) {
                        break;
                    }
                    goto label_24;
                }
                p00 = p00.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        z = false;
    label_24:
        this.unlock();
        this.postWriteCleanup();
        return z;
        try {
            p00 = p00.getNext();
            goto label_7;
        }
        catch(Throwable throwable0) {
        }
        this.unlock();
        this.postWriteCleanup();
        throw throwable0;
    label_33:
        this.unlock();
        this.postWriteCleanup();
        return false;
    }

    public void removeCollectedEntry(p0 p00) {
        this.enqueueNotification(p00.getKey(), p00.getHash(), p00.getValueReference().get(), p00.getValueReference().getWeight(), RemovalCause.COLLECTED);
        this.writeQueue.remove(p00);
        this.accessQueue.remove(p00);
    }

    public boolean removeEntry(p0 p00, int v, RemovalCause removalCause0) {
        AtomicReferenceArray atomicReferenceArray0 = this.table;
        int v1 = atomicReferenceArray0.length() - 1 & v;
        Object object0 = atomicReferenceArray0.get(v1);
        for(p0 p01 = (p0)object0; p01 != null; p01 = p01.getNext()) {
            if(p01 == p00) {
                ++this.modCount;
                p0 p02 = this.removeValueFromChain(((p0)object0), p01, p01.getKey(), v, p01.getValueReference().get(), p01.getValueReference(), removalCause0);
                int v2 = this.count - 1;
                atomicReferenceArray0.set(v1, p02);
                this.count = v2;
                return true;
            }
        }
        return false;
    }

    public p0 removeEntryFromChain(p0 p00, p0 p01) {
        int v = this.count;
        p0 p02 = p01.getNext();
        while(p00 != p01) {
            p0 p03 = this.copyEntry(p00, p02);
            if(p03 == null) {
                this.removeCollectedEntry(p00);
                --v;
            }
            else {
                p02 = p03;
            }
            p00 = p00.getNext();
        }
        this.count = v;
        return p02;
    }

    public boolean removeLoadingValue(Object object0, int v, M m0) {
        this.lock();
        try {
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v1 = atomicReferenceArray0.length() - 1 & v;
            p0 p00 = (p0)atomicReferenceArray0.get(v1);
            p0 p01 = p00;
            while(true) {
                if(p01 == null) {
                    goto label_23;
                }
                Object object1 = p01.getKey();
                if(p01.getHash() != v || object1 == null || !this.map.f.equivalent(object0, object1)) {
                    p01 = p01.getNext();
                    continue;
                }
                if(p01.getValueReference() == m0) {
                    if(m0.isActive()) {
                        p01.setValueReference(m0.getOldValue());
                    }
                    else {
                        atomicReferenceArray0.set(v1, this.removeEntryFromChain(p00, p01));
                    }
                    goto label_20;
                }
                goto label_23;
            }
        }
        catch(Throwable throwable0) {
        }
        this.unlock();
        this.postWriteCleanup();
        throw throwable0;
    label_20:
        this.unlock();
        this.postWriteCleanup();
        return true;
    label_23:
        this.unlock();
        this.postWriteCleanup();
        return false;
    }

    public p0 removeValueFromChain(p0 p00, p0 p01, Object object0, int v, Object object1, X x0, RemovalCause removalCause0) {
        this.enqueueNotification(object0, v, object1, x0.getWeight(), removalCause0);
        this.writeQueue.remove(p01);
        this.accessQueue.remove(p01);
        if(x0.isLoading()) {
            x0.notifyNewValue(null);
            return p00;
        }
        return this.removeEntryFromChain(p00, p01);
    }

    public Object replace(Object object0, int v, Object object1) {
        Object object4;
        p0 p00;
        this.lock();
        try {
            long v1 = this.map.q.read();
            this.preWriteCleanup(v1);
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v2 = v & atomicReferenceArray0.length() - 1;
            Object object2 = atomicReferenceArray0.get(v2);
            p00 = (p0)object2;
            while(true) {
            label_7:
                if(p00 == null) {
                    goto label_33;
                }
                Object object3 = p00.getKey();
                if(p00.getHash() == v && object3 != null && this.map.f.equivalent(object0, object3)) {
                    X x0 = p00.getValueReference();
                    object4 = x0.get();
                    if(object4 == null) {
                        if(!x0.isActive()) {
                            goto label_33;
                        }
                        ++this.modCount;
                        p0 p01 = this.removeValueFromChain(((p0)object2), p00, object3, v, null, x0, RemovalCause.COLLECTED);
                        int v3 = this.count - 1;
                        atomicReferenceArray0.set(v2, p01);
                        this.count = v3;
                        goto label_33;
                    }
                    ++this.modCount;
                    this.enqueueNotification(object0, v, object4, x0.getWeight(), RemovalCause.REPLACED);
                    this.setValue(p00, object0, object1, v1);
                    this.evictEntries(p00);
                    break;
                }
                p00 = p00.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return object4;
        try {
            p00 = p00.getNext();
            goto label_7;
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
    label_33:
        this.unlock();
        this.postWriteCleanup();
        return null;
    }

    public boolean replace(Object object0, int v, Object object1, Object object2) {
        X x0;
        Object object4;
        p0 p00;
        Object object3;
        int v2;
        AtomicReferenceArray atomicReferenceArray0;
        long v1;
        this.lock();
        try {
            v1 = this.map.q.read();
            this.preWriteCleanup(v1);
            atomicReferenceArray0 = this.table;
            v2 = v & atomicReferenceArray0.length() - 1;
            object3 = atomicReferenceArray0.get(v2);
            p00 = (p0)object3;
            while(true) {
                if(p00 == null) {
                    goto label_36;
                }
                object4 = p00.getKey();
                if(p00.getHash() == v && object4 != null && this.map.f.equivalent(object0, object4)) {
                    x0 = p00.getValueReference();
                    Object object5 = x0.get();
                    if(object5 != null) {
                        if(this.map.g.equivalent(object1, object5)) {
                            ++this.modCount;
                            this.enqueueNotification(object0, v, object5, x0.getWeight(), RemovalCause.REPLACED);
                            this.setValue(p00, object0, object2, v1);
                            this.evictEntries(p00);
                            break;
                        }
                        goto label_21;
                    }
                    goto label_23;
                }
                p00 = p00.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return true;
        try {
        label_21:
            this.recordLockedRead(p00, v1);
            goto label_36;
        label_23:
            if(!x0.isActive()) {
                goto label_36;
            }
            ++this.modCount;
            p0 p01 = this.removeValueFromChain(((p0)object3), p00, object4, v, null, x0, RemovalCause.COLLECTED);
            int v3 = this.count - 1;
            atomicReferenceArray0.set(v2, p01);
            this.count = v3;
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
    label_36:
        this.unlock();
        this.postWriteCleanup();
        return false;
    }

    public void runLockedCleanup(long v) {
        if(this.tryLock()) {
            try {
                this.drainReferenceQueues();
                this.expireEntries(v);
                this.readCount.set(0);
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
        }
    }

    public void runUnlockedCleanup() {
        if(!this.isHeldByCurrentThread()) {
            k0 k00 = this.map;
            RemovalNotification removalNotification0;
            while((removalNotification0 = (RemovalNotification)k00.o.poll()) != null) {
                try {
                    k00.p.onRemoval(removalNotification0);
                }
                catch(Throwable throwable0) {
                    k0.x.log(Level.WARNING, "Exception thrown by removal listener", throwable0);
                }
            }
        }
    }

    public Object scheduleRefresh(p0 p00, Object object0, int v, Object object1, long v1, v v2) {
        if(this.map.n > 0L && v1 - p00.getWriteTime() > this.map.n && !p00.getValueReference().isLoading()) {
            Object object2 = this.refresh(object0, v, v2, true);
            return object2 == null ? object1 : object2;
        }
        return object1;
    }

    public void setValue(p0 p00, Object object0, Object object1, long v) {
        X x0 = p00.getValueReference();
        int v1 = this.map.k.weigh(object0, object1);
        j0.checkState(v1 >= 0, "Weights must be non-negative");
        p00.setValueReference(this.map.i.referenceValue(this, p00, object1, v1));
        this.recordWrite(p00, v1, v);
        x0.notifyNewValue(object1);
    }

    public boolean storeLoadedValue(Object object0, int v, M m0, Object object1) {
        p0 p00;
        int v4;
        AtomicReferenceArray atomicReferenceArray0;
        int v3;
        long v1;
        this.lock();
        try {
            v1 = this.map.q.read();
            this.preWriteCleanup(v1);
            int v2 = this.count + 1;
            if(v2 > this.threshold) {
                this.expand();
                v2 = this.count + 1;
            }
            v3 = v2;
            atomicReferenceArray0 = this.table;
            v4 = v & atomicReferenceArray0.length() - 1;
            p00 = (p0)atomicReferenceArray0.get(v4);
            p0 p01 = p00;
            while(true) {
                if(p01 == null) {
                    goto label_32;
                }
                Object object2 = p01.getKey();
                if(p01.getHash() == v && object2 != null && this.map.f.equivalent(object0, object2)) {
                    X x0 = p01.getValueReference();
                    Object object3 = x0.get();
                    if(m0 == x0 || object3 == null && x0 != k0.y) {
                        ++this.modCount;
                        if(m0.isActive()) {
                            this.enqueueNotification(object0, v, object3, m0.getWeight(), (object3 == null ? RemovalCause.COLLECTED : RemovalCause.REPLACED));
                            --v3;
                        }
                        this.setValue(p01, object0, object1, v1);
                        this.count = v3;
                        this.evictEntries(p01);
                        goto label_43;
                    }
                    this.enqueueNotification(object0, v, object1, 0, RemovalCause.REPLACED);
                    break;
                }
                p01 = p01.getNext();
            }
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
        this.unlock();
        this.postWriteCleanup();
        return false;
        try {
        label_32:
            ++this.modCount;
            p0 p02 = this.newEntry(object0, v, p00);
            this.setValue(p02, object0, object1, v1);
            atomicReferenceArray0.set(v4, p02);
            this.count = v3;
            this.evictEntries(p02);
        }
        catch(Throwable throwable0) {
            this.unlock();
            this.postWriteCleanup();
            throw throwable0;
        }
    label_43:
        this.unlock();
        this.postWriteCleanup();
        return true;
    }

    public void tryDrainReferenceQueues() {
        if(this.tryLock()) {
            try {
                this.drainReferenceQueues();
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
        }
    }

    public void tryExpireEntries(long v) {
        if(this.tryLock()) {
            try {
                this.expireEntries(v);
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
        }
    }

    public Object waitForLoadingValue(p0 p00, Object object0, X x0) {
        Object object1;
        if(!x0.isLoading()) {
            throw new AssertionError();
        }
        j0.checkState(!Thread.holdsLock(p00), "Recursive load of: %s", object0);
        try {
            object1 = x0.waitForValue();
            if(object1 == null) {
                throw new CacheLoader.InvalidCacheLoadException("CacheLoader returned null for key " + object0 + ".");
            }
            this.recordRead(p00, this.map.q.read());
        }
        catch(Throwable throwable0) {
            this.statsCounter.recordMisses(1);
            throw throwable0;
        }
        this.statsCounter.recordMisses(1);
        return object1;
    }
}

