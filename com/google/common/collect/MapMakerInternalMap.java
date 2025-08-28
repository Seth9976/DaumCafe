package com.google.common.collect;

import com.google.common.base.P;
import com.google.common.base.c0;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

class MapMakerInternalMap extends AbstractMap implements Serializable, ConcurrentMap {
    static abstract class AbstractSerializationProxy extends o1 implements Serializable {
        final int concurrencyLevel;
        transient ConcurrentMap delegate;
        final P keyEquivalence;
        final Strength keyStrength;
        private static final long serialVersionUID = 3L;
        final P valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength mapMakerInternalMap$Strength0, Strength mapMakerInternalMap$Strength1, P p0, P p1, int v, ConcurrentMap concurrentMap0) {
            super();
            this.keyStrength = mapMakerInternalMap$Strength0;
            this.valueStrength = mapMakerInternalMap$Strength1;
            this.keyEquivalence = p0;
            this.valueEquivalence = p1;
            this.concurrencyLevel = v;
            this.delegate = concurrentMap0;
        }

        @Override  // com.google.common.collect.w1
        public Object delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.collect.r1
        public Map delegate() {
            return this.delegate();
        }

        @Override  // com.google.common.collect.o1
        public ConcurrentMap delegate() {
            return this.delegate;
        }

        public void readEntries(ObjectInputStream objectInputStream0) {
            Object object0;
            while((object0 = objectInputStream0.readObject()) != null) {
                Object object1 = objectInputStream0.readObject();
                this.delegate.put(object0, object1);
            }
        }

        public s3 readMapMaker(ObjectInputStream objectInputStream0) {
            int v = objectInputStream0.readInt();
            s3 s30 = new s3().initialCapacity(v);
            boolean z = false;
            j0.checkState(s30.d == null, "Key strength was already set to %s", s30.d);
            s30.d = (Strength)j0.checkNotNull(this.keyStrength);
            Strength mapMakerInternalMap$Strength0 = Strength.STRONG;
            if(this.keyStrength != mapMakerInternalMap$Strength0) {
                s30.a = true;
            }
            j0.checkState(s30.e == null, "Value strength was already set to %s", s30.e);
            s30.e = (Strength)j0.checkNotNull(this.valueStrength);
            if(this.valueStrength != mapMakerInternalMap$Strength0) {
                s30.a = true;
            }
            P p0 = this.keyEquivalence;
            P p1 = s30.f;
            if(p1 == null) {
                z = true;
            }
            j0.checkState(z, "key equivalence was already set to %s", p1);
            s30.f = (P)j0.checkNotNull(p0);
            s30.a = true;
            return s30.concurrencyLevel(this.concurrencyLevel);
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream0) {
            objectOutputStream0.writeInt(this.delegate.size());
            for(Object object0: this.delegate.entrySet()) {
                objectOutputStream0.writeObject(((Map.Entry)object0).getKey());
                objectOutputStream0.writeObject(((Map.Entry)object0).getValue());
            }
            objectOutputStream0.writeObject(null);
        }
    }

    static abstract class Segment extends ReentrantLock {
        volatile int count;
        final MapMakerInternalMap map;
        final int maxSegmentSize;
        int modCount;
        final AtomicInteger readCount;
        volatile AtomicReferenceArray table;
        int threshold;

        public Segment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super();
            this.readCount = new AtomicInteger();
            this.map = mapMakerInternalMap0;
            this.maxSegmentSize = v1;
            this.initTable(this.newEntryArray(v));
        }

        public abstract A3 castForTesting(A3 arg1);

        public void clear() {
            if(this.count != 0) {
                this.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray0 = this.table;
                    for(int v = 0; v < atomicReferenceArray0.length(); ++v) {
                        atomicReferenceArray0.set(v, null);
                    }
                    this.maybeClearReferenceQueues();
                    this.readCount.set(0);
                    ++this.modCount;
                    this.count = 0;
                }
                catch(Throwable throwable0) {
                    this.unlock();
                    throw throwable0;
                }
                this.unlock();
            }
        }

        public void clearReferenceQueue(ReferenceQueue referenceQueue0) {
            while(referenceQueue0.poll() != null) {
            }
        }

        public boolean clearValueForTesting(Object object0, int v, V3 v30) {
            this.lock();
            try {
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                A3 a31 = a30;
                while(true) {
                    if(a31 == null) {
                        goto label_20;
                    }
                    Object object1 = a31.getKey();
                    if(a31.getHash() != v || object1 == null || !this.map.keyEquivalence.equivalent(object0, object1)) {
                        a31 = a31.getNext();
                        continue;
                    }
                    if(((U3)a31).getValueReference() == v30) {
                        atomicReferenceArray0.set(v1, this.removeFromChain(a30, a31));
                        break;
                    }
                    goto label_18;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return true;
        label_18:
            this.unlock();
            return false;
        label_20:
            this.unlock();
            return false;
        }

        public boolean containsKey(Object object0, int v) {
            boolean z = false;
            if(this.count != 0) {
                try {
                    A3 a30 = this.getLiveEntry(object0, v);
                    if(a30 != null && a30.getValue() != null) {
                        z = true;
                    }
                }
                catch(Throwable throwable0) {
                    this.postReadCleanup();
                    throw throwable0;
                }
                this.postReadCleanup();
                return z;
            }
            this.postReadCleanup();
            return false;
        }

        public boolean containsValue(Object object0) {
            int v1;
            if(this.count != 0) {
                try {
                    AtomicReferenceArray atomicReferenceArray0 = this.table;
                    int v = atomicReferenceArray0.length();
                    v1 = 0;
                alab1:
                    while(true) {
                        if(v1 >= v) {
                            goto label_18;
                        }
                        for(A3 a30 = (A3)atomicReferenceArray0.get(v1); true; a30 = a30.getNext()) {
                            if(a30 == null) {
                                ++v1;
                                break;
                            }
                            Object object1 = this.getLiveValue(a30);
                            if(object1 != null && this.map.valueEquivalence().equivalent(object0, object1)) {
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
        label_18:
            this.postReadCleanup();
            return false;
        }

        public A3 copyEntry(A3 a30, A3 a31) {
            Segment mapMakerInternalMap$Segment0 = this.self();
            return this.map.entryHelper.copy(mapMakerInternalMap$Segment0, a30, a31);
        }

        public A3 copyForTesting(A3 a30, A3 a31) {
            Segment mapMakerInternalMap$Segment0 = this.self();
            A3 a32 = this.castForTesting(a30);
            A3 a33 = this.castForTesting(a31);
            return this.map.entryHelper.copy(mapMakerInternalMap$Segment0, a32, a33);
        }

        public void drainKeyReferenceQueue(ReferenceQueue referenceQueue0) {
            int v = 0;
            do {
                Reference reference0 = referenceQueue0.poll();
                if(reference0 == null) {
                    break;
                }
                this.map.reclaimKey(((A3)reference0));
                ++v;
            }
            while(v != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue referenceQueue0) {
            int v = 0;
            do {
                Reference reference0 = referenceQueue0.poll();
                if(reference0 == null) {
                    break;
                }
                this.map.reclaimValue(((V3)reference0));
                ++v;
            }
            while(v != 16);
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
                A3 a30 = (A3)atomicReferenceArray0.get(v3);
                if(a30 != null) {
                    A3 a31 = a30.getNext();
                    int v4 = a30.getHash() & v2 - 1;
                    if(a31 == null) {
                        atomicReferenceArray1.set(v4, a30);
                    }
                    else {
                        A3 a32 = a30;
                        while(a31 != null) {
                            int v5 = a31.getHash() & v2 - 1;
                            if(v5 != v4) {
                                a32 = a31;
                                v4 = v5;
                            }
                            a31 = a31.getNext();
                        }
                        atomicReferenceArray1.set(v4, a32);
                        while(a30 != a32) {
                            int v6 = a30.getHash() & v2 - 1;
                            A3 a33 = this.copyEntry(a30, ((A3)atomicReferenceArray1.get(v6)));
                            if(a33 == null) {
                                --v1;
                            }
                            else {
                                atomicReferenceArray1.set(v6, a33);
                            }
                            a30 = a30.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArray1;
            this.count = v1;
        }

        public Object get(Object object0, int v) {
            Object object1;
            try {
                A3 a30 = this.getLiveEntry(object0, v);
                if(a30 != null) {
                    object1 = a30.getValue();
                    if(object1 == null) {
                        this.tryDrainReferenceQueues();
                    }
                    goto label_9;
                }
                goto label_11;
            }
            catch(Throwable throwable0) {
                this.postReadCleanup();
                throw throwable0;
            }
        label_9:
            this.postReadCleanup();
            return object1;
        label_11:
            this.postReadCleanup();
            return null;
        }

        public A3 getEntry(Object object0, int v) {
            if(this.count != 0) {
                for(A3 a30 = this.getFirst(v); a30 != null; a30 = a30.getNext()) {
                    if(a30.getHash() == v) {
                        Object object1 = a30.getKey();
                        if(object1 == null) {
                            this.tryDrainReferenceQueues();
                        }
                        else if(this.map.keyEquivalence.equivalent(object0, object1)) {
                            return a30;
                        }
                    }
                }
            }
            return null;
        }

        public A3 getFirst(int v) {
            return (A3)this.table.get(v & this.table.length() - 1);
        }

        public ReferenceQueue getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public A3 getLiveEntry(Object object0, int v) {
            return this.getEntry(object0, v);
        }

        public Object getLiveValue(A3 a30) {
            if(a30.getKey() == null) {
                this.tryDrainReferenceQueues();
                return null;
            }
            Object object0 = a30.getValue();
            if(object0 == null) {
                this.tryDrainReferenceQueues();
                return null;
            }
            return object0;
        }

        public Object getLiveValueForTesting(A3 a30) {
            return this.getLiveValue(this.castForTesting(a30));
        }

        public ReferenceQueue getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public V3 getWeakValueReferenceForTesting(A3 a30) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray atomicReferenceArray0) {
            int v = atomicReferenceArray0.length() * 3 / 4;
            this.threshold = v;
            if(v == this.maxSegmentSize) {
                this.threshold = v + 1;
            }
            this.table = atomicReferenceArray0;
        }

        public static boolean isCollected(A3 a30) {
            return a30.getValue() == null;
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public AtomicReferenceArray newEntryArray(int v) {
            return new AtomicReferenceArray(v);
        }

        public A3 newEntryForTesting(Object object0, int v, A3 a30) {
            Segment mapMakerInternalMap$Segment0 = this.self();
            A3 a31 = this.castForTesting(a30);
            return this.map.entryHelper.newEntry(mapMakerInternalMap$Segment0, object0, v, a31);
        }

        public V3 newWeakValueReferenceForTesting(A3 a30, Object object0) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if((this.readCount.incrementAndGet() & 0x3F) == 0) {
                this.runCleanup();
            }
        }

        public void preWriteCleanup() {
            this.runLockedCleanup();
        }

        public Object put(Object object0, int v, Object object1, boolean z) {
            Object object3;
            A3 a31;
            A3 a30;
            int v2;
            AtomicReferenceArray atomicReferenceArray0;
            int v1;
            this.lock();
            try {
                this.preWriteCleanup();
                v1 = this.count + 1;
                if(v1 > this.threshold) {
                    this.expand();
                    v1 = this.count + 1;
                }
                atomicReferenceArray0 = this.table;
                v2 = atomicReferenceArray0.length() - 1 & v;
                a30 = (A3)atomicReferenceArray0.get(v2);
                a31 = a30;
                while(true) {
                    if(a31 == null) {
                        goto label_29;
                    }
                    Object object2 = a31.getKey();
                    if(a31.getHash() != v || object2 == null || !this.map.keyEquivalence.equivalent(object0, object2)) {
                        a31 = a31.getNext();
                        continue;
                    }
                    object3 = a31.getValue();
                    if(object3 == null) {
                        ++this.modCount;
                        this.setValue(a31, object1);
                        this.count = this.count;
                        break;
                    }
                    goto label_22;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return null;
        label_22:
            if(z) {
                this.unlock();
                return object3;
            }
            try {
                ++this.modCount;
                this.setValue(a31, object1);
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return object3;
            try {
            label_29:
                ++this.modCount;
                Segment mapMakerInternalMap$Segment0 = this.self();
                A3 a32 = this.map.entryHelper.newEntry(mapMakerInternalMap$Segment0, object0, v, a30);
                this.setValue(a32, object1);
                atomicReferenceArray0.set(v2, a32);
                this.count = v1;
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return null;
        }

        public boolean reclaimKey(A3 a30, int v) {
            this.lock();
            try {
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = v & atomicReferenceArray0.length() - 1;
                A3 a31 = (A3)atomicReferenceArray0.get(v1);
                A3 a32 = a31;
                while(true) {
                    if(a32 == null) {
                        goto label_20;
                    }
                    if(a32 == a30) {
                        ++this.modCount;
                        A3 a33 = this.removeFromChain(a31, a32);
                        int v2 = this.count - 1;
                        atomicReferenceArray0.set(v1, a33);
                        this.count = v2;
                        break;
                    }
                    a32 = a32.getNext();
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return true;
        label_20:
            this.unlock();
            return false;
        }

        public boolean reclaimValue(Object object0, int v, V3 v30) {
            this.lock();
            try {
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                A3 a31 = a30;
                while(true) {
                    if(a31 == null) {
                        goto label_24;
                    }
                    Object object1 = a31.getKey();
                    if(a31.getHash() != v || object1 == null || !this.map.keyEquivalence.equivalent(object0, object1)) {
                        a31 = a31.getNext();
                        continue;
                    }
                    if(((U3)a31).getValueReference() == v30) {
                        ++this.modCount;
                        A3 a32 = this.removeFromChain(a30, a31);
                        int v2 = this.count - 1;
                        atomicReferenceArray0.set(v1, a32);
                        this.count = v2;
                        break;
                    }
                    goto label_22;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return true;
        label_22:
            this.unlock();
            return false;
        label_24:
            this.unlock();
            return false;
        }

        public Object remove(Object object0, int v) {
            Object object2;
            this.lock();
            try {
                this.preWriteCleanup();
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                A3 a31 = a30;
                while(true) {
                    if(a31 == null) {
                        goto label_26;
                    }
                    Object object1 = a31.getKey();
                    if(a31.getHash() != v || object1 == null || !this.map.keyEquivalence.equivalent(object0, object1)) {
                        a31 = a31.getNext();
                        continue;
                    }
                    object2 = a31.getValue();
                    if(object2 != null || Segment.isCollected(a31)) {
                        ++this.modCount;
                        A3 a32 = this.removeFromChain(a30, a31);
                        int v2 = this.count - 1;
                        atomicReferenceArray0.set(v1, a32);
                        this.count = v2;
                        break;
                    }
                    goto label_24;
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return object2;
        label_24:
            this.unlock();
            return null;
        label_26:
            this.unlock();
            return null;
        }

        public boolean remove(Object object0, int v, Object object1) {
            boolean z;
            A3 a31;
            this.lock();
            try {
                this.preWriteCleanup();
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                a31 = a30;
                while(true) {
                label_6:
                    z = false;
                    if(a31 == null) {
                        goto label_29;
                    }
                    Object object2 = a31.getKey();
                    if(a31.getHash() == v && object2 != null && this.map.keyEquivalence.equivalent(object0, object2)) {
                        Object object3 = a31.getValue();
                        if(this.map.valueEquivalence().equivalent(object1, object3)) {
                            z = true;
                        }
                        else if(Segment.isCollected(a31)) {
                        }
                        else {
                            goto label_22;
                        }
                        ++this.modCount;
                        A3 a32 = this.removeFromChain(a30, a31);
                        int v2 = this.count - 1;
                        atomicReferenceArray0.set(v1, a32);
                        this.count = v2;
                        break;
                    }
                    a31 = a31.getNext();
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return z;
        label_22:
            this.unlock();
            return false;
            try {
                a31 = a31.getNext();
                goto label_6;
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
        label_29:
            this.unlock();
            return false;
        }

        public boolean removeEntryForTesting(A3 a30) {
            int v = a30.getHash();
            AtomicReferenceArray atomicReferenceArray0 = this.table;
            int v1 = v & atomicReferenceArray0.length() - 1;
            A3 a31 = (A3)atomicReferenceArray0.get(v1);
            for(A3 a32 = a31; a32 != null; a32 = a32.getNext()) {
                if(a32 == a30) {
                    ++this.modCount;
                    A3 a33 = this.removeFromChain(a31, a32);
                    int v2 = this.count - 1;
                    atomicReferenceArray0.set(v1, a33);
                    this.count = v2;
                    return true;
                }
            }
            return false;
        }

        public A3 removeFromChain(A3 a30, A3 a31) {
            int v = this.count;
            A3 a32 = a31.getNext();
            while(a30 != a31) {
                A3 a33 = this.copyEntry(a30, a32);
                if(a33 == null) {
                    --v;
                }
                else {
                    a32 = a33;
                }
                a30 = a30.getNext();
            }
            this.count = v;
            return a32;
        }

        public A3 removeFromChainForTesting(A3 a30, A3 a31) {
            return this.removeFromChain(this.castForTesting(a30), this.castForTesting(a31));
        }

        public boolean removeTableEntryForTesting(A3 a30) {
            return this.removeEntryForTesting(this.castForTesting(a30));
        }

        public Object replace(Object object0, int v, Object object1) {
            Object object3;
            A3 a31;
            this.lock();
            try {
                this.preWriteCleanup();
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                a31 = a30;
                while(true) {
                label_6:
                    if(a31 == null) {
                        goto label_28;
                    }
                    Object object2 = a31.getKey();
                    if(a31.getHash() == v && object2 != null && this.map.keyEquivalence.equivalent(object0, object2)) {
                        object3 = a31.getValue();
                        if(object3 == null) {
                            if(Segment.isCollected(a31)) {
                                ++this.modCount;
                                A3 a32 = this.removeFromChain(a30, a31);
                                int v2 = this.count - 1;
                                atomicReferenceArray0.set(v1, a32);
                                this.count = v2;
                            }
                            break;
                        }
                        goto label_19;
                    }
                    a31 = a31.getNext();
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return null;
            try {
            label_19:
                ++this.modCount;
                this.setValue(a31, object1);
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return object3;
            try {
                a31 = a31.getNext();
                goto label_6;
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
        label_28:
            this.unlock();
            return null;
        }

        public boolean replace(Object object0, int v, Object object1, Object object2) {
            A3 a31;
            this.lock();
            try {
                this.preWriteCleanup();
                AtomicReferenceArray atomicReferenceArray0 = this.table;
                int v1 = atomicReferenceArray0.length() - 1 & v;
                A3 a30 = (A3)atomicReferenceArray0.get(v1);
                a31 = a30;
                while(true) {
                label_6:
                    if(a31 == null) {
                        goto label_31;
                    }
                    Object object3 = a31.getKey();
                    if(a31.getHash() == v && object3 != null && this.map.keyEquivalence.equivalent(object0, object3)) {
                        Object object4 = a31.getValue();
                        if(object4 == null) {
                            if(Segment.isCollected(a31)) {
                                ++this.modCount;
                                A3 a32 = this.removeFromChain(a30, a31);
                                int v2 = this.count - 1;
                                atomicReferenceArray0.set(v1, a32);
                                this.count = v2;
                            }
                            break;
                        }
                        goto label_19;
                    }
                    a31 = a31.getNext();
                }
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
            this.unlock();
            return false;
            try {
            label_19:
                if(this.map.valueEquivalence().equivalent(object1, object4)) {
                    ++this.modCount;
                    this.setValue(a31, object2);
                    goto label_22;
                }
                goto label_24;
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
        label_22:
            this.unlock();
            return true;
        label_24:
            this.unlock();
            return false;
            try {
                a31 = a31.getNext();
                goto label_6;
            }
            catch(Throwable throwable0) {
                this.unlock();
                throw throwable0;
            }
        label_31:
            this.unlock();
            return false;
        }

        public void runCleanup() {
            this.runLockedCleanup();
        }

        public void runLockedCleanup() {
            if(this.tryLock()) {
                try {
                    this.maybeDrainReferenceQueues();
                    this.readCount.set(0);
                }
                catch(Throwable throwable0) {
                    this.unlock();
                    throw throwable0;
                }
                this.unlock();
            }
        }

        public abstract Segment self();

        public void setTableEntryForTesting(int v, A3 a30) {
            this.table.set(v, this.castForTesting(a30));
        }

        public void setValue(A3 a30, Object object0) {
            Segment mapMakerInternalMap$Segment0 = this.self();
            this.map.entryHelper.setValue(mapMakerInternalMap$Segment0, a30, object0);
        }

        public void setValueForTesting(A3 a30, Object object0) {
            Segment mapMakerInternalMap$Segment0 = this.self();
            A3 a31 = this.castForTesting(a30);
            this.map.entryHelper.setValue(mapMakerInternalMap$Segment0, a31, object0);
        }

        public void setWeakValueReferenceForTesting(A3 a30, V3 v30) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if(this.tryLock()) {
                try {
                    this.maybeDrainReferenceQueues();
                }
                catch(Throwable throwable0) {
                    this.unlock();
                    throw throwable0;
                }
                this.unlock();
            }
        }
    }

    static final class SerializationProxy extends AbstractSerializationProxy {
        private static final long serialVersionUID = 3L;

        public SerializationProxy(Strength mapMakerInternalMap$Strength0, Strength mapMakerInternalMap$Strength1, P p0, P p1, int v, ConcurrentMap concurrentMap0) {
            super(mapMakerInternalMap$Strength0, mapMakerInternalMap$Strength1, p0, p1, v, concurrentMap0);
        }

        private void readObject(ObjectInputStream objectInputStream0) {
            objectInputStream0.defaultReadObject();
            this.delegate = this.readMapMaker(objectInputStream0).makeMap();
            this.readEntries(objectInputStream0);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream0) {
            objectOutputStream0.defaultWriteObject();
            this.writeMapTo(objectOutputStream0);
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    static abstract class Strength extends Enum {
        private static final Strength[] $VALUES;
        public static final enum Strength STRONG;
        public static final enum Strength WEAK;

        private static Strength[] $values() [...] // Inlined contents

        static {
            Strength.STRONG = new Strength("STRONG", 0) {
                {
                    super(s, v, null);
                }

                @Override  // com.google.common.collect.MapMakerInternalMap$Strength
                public P defaultEquivalence() {
                    return P.equals();
                }
            };
            Strength.WEAK = new Strength("WEAK", 1) {
                {
                    super(s, v, null);
                }

                @Override  // com.google.common.collect.MapMakerInternalMap$Strength
                public P defaultEquivalence() {
                    return P.identity();
                }
            };
            Strength.$VALUES = new Strength[]{Strength.STRONG, Strength.WEAK};
        }

        private Strength(String s, int v) {
            super(s, v);
        }

        public Strength(String s, int v, t3 t30) {
            this(s, v);
        }

        public abstract P defaultEquivalence();

        public static Strength valueOf(String s) {
            return (Strength)Enum.valueOf(Strength.class, s);
        }

        public static Strength[] values() {
            return (Strength[])Strength.$VALUES.clone();
        }
    }

    static final class StrongKeyDummyValueSegment extends Segment {
        public StrongKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (G3)a30;
        }

        public G3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public StrongKeyDummyValueSegment self() [...] // Inlined contents
    }

    static final class StrongKeyStrongValueSegment extends Segment {
        public StrongKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (I3)a30;
        }

        public I3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public StrongKeyStrongValueSegment self() [...] // Inlined contents
    }

    static final class StrongKeyWeakValueSegment extends Segment {
        private final ReferenceQueue queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
            this.queueForValues = new ReferenceQueue();
        }

        public static ReferenceQueue access$100(StrongKeyWeakValueSegment mapMakerInternalMap$StrongKeyWeakValueSegment0) {
            return mapMakerInternalMap$StrongKeyWeakValueSegment0.queueForValues;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (K3)a30;
        }

        public K3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public ReferenceQueue getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public V3 getWeakValueReferenceForTesting(A3 a30) {
            return ((K3)a30).getValueReference();
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeClearReferenceQueues() {
            this.clearReferenceQueue(this.queueForValues);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeDrainReferenceQueues() {
            this.drainValueReferenceQueue(this.queueForValues);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public V3 newWeakValueReferenceForTesting(A3 a30, Object object0) {
            return new W3(this.queueForValues, object0, ((K3)a30));
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public StrongKeyWeakValueSegment self() [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void setWeakValueReferenceForTesting(A3 a30, V3 v30) {
            V3 v31 = ((K3)a30).e;
            ((K3)a30).e = v30;
            v31.clear();
        }
    }

    static final class WeakKeyDummyValueSegment extends Segment {
        private final ReferenceQueue queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
            this.queueForKeys = new ReferenceQueue();
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (P3)a30;
        }

        public P3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public ReferenceQueue getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeClearReferenceQueues() {
            this.clearReferenceQueue(this.queueForKeys);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeDrainReferenceQueues() {
            this.drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public WeakKeyDummyValueSegment self() [...] // Inlined contents
    }

    static final class WeakKeyStrongValueSegment extends Segment {
        private final ReferenceQueue queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
            this.queueForKeys = new ReferenceQueue();
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (R3)a30;
        }

        public R3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public ReferenceQueue getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeClearReferenceQueues() {
            this.clearReferenceQueue(this.queueForKeys);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeDrainReferenceQueues() {
            this.drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public WeakKeyStrongValueSegment self() [...] // Inlined contents
    }

    static final class WeakKeyWeakValueSegment extends Segment {
        private final ReferenceQueue queueForKeys;
        private final ReferenceQueue queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
            super(mapMakerInternalMap0, v, v1);
            this.queueForKeys = new ReferenceQueue();
            this.queueForValues = new ReferenceQueue();
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public A3 castForTesting(A3 a30) {
            return (T3)a30;
        }

        public T3 castForTesting(A3 a30) [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public ReferenceQueue getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public ReferenceQueue getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public V3 getWeakValueReferenceForTesting(A3 a30) {
            return ((T3)a30).getValueReference();
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeClearReferenceQueues() {
            this.clearReferenceQueue(this.queueForKeys);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void maybeDrainReferenceQueues() {
            this.drainKeyReferenceQueue(this.queueForKeys);
            this.drainValueReferenceQueue(this.queueForValues);
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public V3 newWeakValueReferenceForTesting(A3 a30, Object object0) {
            return new W3(this.queueForValues, object0, ((T3)a30));
        }

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public Segment self() {
            return this;
        }

        public WeakKeyWeakValueSegment self() [...] // Inlined contents

        @Override  // com.google.common.collect.MapMakerInternalMap$Segment
        public void setWeakValueReferenceForTesting(A3 a30, V3 v30) {
            V3 v31 = ((T3)a30).d;
            ((T3)a30).d = v30;
            v31.clear();
        }
    }

    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60L;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 0x3F;
    static final int MAXIMUM_CAPACITY = 0x40000000;
    static final int MAX_SEGMENTS = 0x10000;
    static final V3 UNSET_WEAK_VALUE_REFERENCE = null;
    final int concurrencyLevel;
    final transient B3 entryHelper;
    transient Set entrySet;
    final P keyEquivalence;
    transient Set keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment[] segments;
    private static final long serialVersionUID = 5L;
    transient Collection values;

    static {
        MapMakerInternalMap.UNSET_WEAK_VALUE_REFERENCE = new t3();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private MapMakerInternalMap(s3 s30, B3 b30) {
        super();
        this.concurrencyLevel = Math.min((s30.c == -1 ? 4 : s30.c), 0x10000);
        this.keyEquivalence = (P)c0.firstNonNull(s30.f, s30.a().defaultEquivalence());
        this.entryHelper = b30;
        int v = Math.min((s30.b == -1 ? 16 : s30.b), 0x40000000);
        int v1 = 1;
        int v3 = 1;
        int v4 = 0;
        while(v3 < this.concurrencyLevel) {
            ++v4;
            v3 <<= 1;
        }
        this.segmentShift = 0x20 - v4;
        this.segmentMask = v3 - 1;
        this.segments = this.newSegmentArray(v3);
        int v5 = v / v3;
        if(v3 * v5 < v) {
            ++v5;
        }
        while(v1 < v5) {
            v1 <<= 1;
        }
        for(int v2 = 0; true; ++v2) {
            Segment[] arr_mapMakerInternalMap$Segment = this.segments;
            if(v2 >= arr_mapMakerInternalMap$Segment.length) {
                break;
            }
            arr_mapMakerInternalMap$Segment[v2] = this.createSegment(v1, -1);
        }
    }

    @Override
    public void clear() {
        Segment[] arr_mapMakerInternalMap$Segment = this.segments;
        for(int v = 0; v < arr_mapMakerInternalMap$Segment.length; ++v) {
            arr_mapMakerInternalMap$Segment[v].clear();
        }
    }

    @Override
    public boolean containsKey(Object object0) {
        if(object0 == null) {
            return false;
        }
        int v = this.hash(object0);
        return this.segmentFor(v).containsKey(object0, v);
    }

    @Override
    public boolean containsValue(Object object0) {
        if(object0 == null) {
            return false;
        }
        Segment[] arr_mapMakerInternalMap$Segment = this.segments;
        int v1 = 0;
        for(long v = -1L; v1 < 3; v = v2) {
            long v2 = 0L;
            for(int v3 = 0; v3 < arr_mapMakerInternalMap$Segment.length; ++v3) {
                Segment mapMakerInternalMap$Segment0 = arr_mapMakerInternalMap$Segment[v3];
                AtomicReferenceArray atomicReferenceArray0 = mapMakerInternalMap$Segment0.table;
                for(int v4 = 0; v4 < atomicReferenceArray0.length(); ++v4) {
                    for(A3 a30 = (A3)atomicReferenceArray0.get(v4); a30 != null; a30 = a30.getNext()) {
                        Object object1 = mapMakerInternalMap$Segment0.getLiveValue(a30);
                        if(object1 != null && this.valueEquivalence().equivalent(object0, object1)) {
                            return true;
                        }
                    }
                }
                v2 += (long)mapMakerInternalMap$Segment0.modCount;
            }
            if(v2 == v) {
                break;
            }
            ++v1;
        }
        return false;
    }

    public A3 copyEntry(A3 a30, A3 a31) {
        return this.segmentFor(a30.getHash()).copyEntry(a30, a31);
    }

    public static MapMakerInternalMap create(s3 s30) {
        Strength mapMakerInternalMap$Strength0 = s30.a();
        Strength mapMakerInternalMap$Strength1 = Strength.STRONG;
        if(mapMakerInternalMap$Strength0 == mapMakerInternalMap$Strength1 && s30.b() == mapMakerInternalMap$Strength1) {
            return new MapMakerInternalMap(s30, H3.a);
        }
        if(s30.a() == mapMakerInternalMap$Strength1 && s30.b() == Strength.WEAK) {
            return new MapMakerInternalMap(s30, J3.a);
        }
        Strength mapMakerInternalMap$Strength2 = s30.a();
        Strength mapMakerInternalMap$Strength3 = Strength.WEAK;
        if(mapMakerInternalMap$Strength2 == mapMakerInternalMap$Strength3 && s30.b() == mapMakerInternalMap$Strength1) {
            return new MapMakerInternalMap(s30, Q3.a);
        }
        if(s30.a() != mapMakerInternalMap$Strength3 || s30.b() != mapMakerInternalMap$Strength3) {
            throw new AssertionError();
        }
        return new MapMakerInternalMap(s30, S3.a);
    }

    public Segment createSegment(int v, int v1) {
        return this.entryHelper.newSegment(this, v, v1);
    }

    public static MapMakerInternalMap createWithDummyValues(s3 s30) {
        Strength mapMakerInternalMap$Strength0 = s30.a();
        Strength mapMakerInternalMap$Strength1 = Strength.STRONG;
        if(mapMakerInternalMap$Strength0 == mapMakerInternalMap$Strength1 && s30.b() == mapMakerInternalMap$Strength1) {
            return new MapMakerInternalMap(s30, F3.a);
        }
        Strength mapMakerInternalMap$Strength2 = s30.a();
        Strength mapMakerInternalMap$Strength3 = Strength.WEAK;
        if(mapMakerInternalMap$Strength2 == mapMakerInternalMap$Strength3 && s30.b() == mapMakerInternalMap$Strength1) {
            return new MapMakerInternalMap(s30, O3.a);
        }
        if(s30.b() == mapMakerInternalMap$Strength3) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    @Override
    public Set entrySet() {
        Set set0 = this.entrySet;
        if(set0 == null) {
            set0 = new y3(this);
            this.entrySet = set0;
        }
        return set0;
    }

    @Override
    public Object get(Object object0) {
        if(object0 == null) {
            return null;
        }
        int v = this.hash(object0);
        return this.segmentFor(v).get(object0, v);
    }

    public A3 getEntry(Object object0) {
        if(object0 == null) {
            return null;
        }
        int v = this.hash(object0);
        return this.segmentFor(v).getEntry(object0, v);
    }

    public Object getLiveValue(A3 a30) {
        return a30.getKey() == null ? null : a30.getValue();
    }

    public int hash(Object object0) {
        return MapMakerInternalMap.rehash(this.keyEquivalence.hash(object0));
    }

    @Override
    public boolean isEmpty() {
        Segment[] arr_mapMakerInternalMap$Segment = this.segments;
        long v = 0L;
        for(int v1 = 0; v1 < arr_mapMakerInternalMap$Segment.length; ++v1) {
            if(arr_mapMakerInternalMap$Segment[v1].count != 0) {
                return false;
            }
            v += (long)arr_mapMakerInternalMap$Segment[v1].modCount;
        }
        if(Long.compare(v, 0L) != 0) {
            for(int v2 = 0; v2 < arr_mapMakerInternalMap$Segment.length; ++v2) {
                if(arr_mapMakerInternalMap$Segment[v2].count != 0) {
                    return false;
                }
                v -= (long)arr_mapMakerInternalMap$Segment[v2].modCount;
            }
            return v == 0L;
        }
        return true;
    }

    public boolean isLiveForTesting(A3 a30) {
        return this.segmentFor(a30.getHash()).getLiveValueForTesting(a30) != null;
    }

    @Override
    public Set keySet() {
        Set set0 = this.keySet;
        if(set0 == null) {
            set0 = new D3(this);
            this.keySet = set0;
        }
        return set0;
    }

    public Strength keyStrength() {
        return this.entryHelper.keyStrength();
    }

    public final Segment[] newSegmentArray(int v) {
        return new Segment[v];
    }

    @Override
    public Object put(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        int v = this.hash(object0);
        return this.segmentFor(v).put(object0, v, object1, false);
    }

    @Override
    public void putAll(Map map0) {
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    @Override
    public Object putIfAbsent(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        int v = this.hash(object0);
        return this.segmentFor(v).put(object0, v, object1, true);
    }

    public void reclaimKey(A3 a30) {
        int v = a30.getHash();
        this.segmentFor(v).reclaimKey(a30, v);
    }

    public void reclaimValue(V3 v30) {
        A3 a30 = v30.getEntry();
        int v = a30.getHash();
        this.segmentFor(v).reclaimValue(a30.getKey(), v, v30);
    }

    public static int rehash(int v) {
        int v1 = v + (v << 15 ^ 0xFFFFCD7D);
        int v2 = v1 ^ v1 >>> 10;
        int v3 = v2 + (v2 << 3);
        int v4 = 0x4005 * (v3 ^ v3 >>> 6);
        return v4 >>> 16 ^ v4;
    }

    @Override
    public Object remove(Object object0) {
        if(object0 == null) {
            return null;
        }
        int v = this.hash(object0);
        return this.segmentFor(v).remove(object0, v);
    }

    @Override
    public boolean remove(Object object0, Object object1) {
        if(object0 != null && object1 != null) {
            int v = this.hash(object0);
            return this.segmentFor(v).remove(object0, v, object1);
        }
        return false;
    }

    @Override
    public Object replace(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        int v = this.hash(object0);
        return this.segmentFor(v).replace(object0, v, object1);
    }

    @Override
    public boolean replace(Object object0, Object object1, Object object2) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object2);
        if(object1 == null) {
            return false;
        }
        int v = this.hash(object0);
        return this.segmentFor(v).replace(object0, v, object1, object2);
    }

    public Segment segmentFor(int v) {
        return this.segments[v >>> this.segmentShift & this.segmentMask];
    }

    @Override
    public int size() {
        Segment[] arr_mapMakerInternalMap$Segment = this.segments;
        long v = 0L;
        for(int v1 = 0; v1 < arr_mapMakerInternalMap$Segment.length; ++v1) {
            v += (long)arr_mapMakerInternalMap$Segment[v1].count;
        }
        return l.saturatedCast(v);
    }

    private static ArrayList toArrayList(Collection collection0) {
        ArrayList arrayList0 = new ArrayList(collection0.size());
        S2.addAll(arrayList0, collection0.iterator());
        return arrayList0;
    }

    public static V3 unsetWeakValueReference() {
        return MapMakerInternalMap.UNSET_WEAK_VALUE_REFERENCE;
    }

    public P valueEquivalence() {
        return this.entryHelper.valueStrength().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.valueStrength();
    }

    @Override
    public Collection values() {
        Collection collection0 = this.values;
        if(collection0 == null) {
            collection0 = new N3(this);
            this.values = collection0;
        }
        return collection0;
    }

    public Object writeReplace() {
        Strength mapMakerInternalMap$Strength0 = this.entryHelper.keyStrength();
        Strength mapMakerInternalMap$Strength1 = this.entryHelper.valueStrength();
        P p0 = this.entryHelper.valueStrength().defaultEquivalence();
        return new SerializationProxy(mapMakerInternalMap$Strength0, mapMakerInternalMap$Strength1, this.keyEquivalence, p0, this.concurrencyLevel, this);
    }
}

