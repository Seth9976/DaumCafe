package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.math.d;
import com.google.common.primitives.l;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

public final class ConcurrentHashMultiset extends K implements Serializable {
    private final transient ConcurrentMap countMap;
    private static final long serialVersionUID = 1L;

    public ConcurrentHashMultiset(ConcurrentMap concurrentMap0) {
        super();
        j0.checkArgument(concurrentMap0.isEmpty(), "the backing map (%s) must be empty", concurrentMap0);
        this.countMap = concurrentMap0;
    }

    @Override  // com.google.common.collect.K
    public int add(Object object0, int v) {
        j0.checkNotNull(object0);
        if(v == 0) {
            return this.count(object0);
        }
        V6.h(v, "occurrences");
        do {
            AtomicInteger atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
            if(atomicInteger0 == null) {
                AtomicInteger atomicInteger1 = new AtomicInteger(v);
                atomicInteger0 = (AtomicInteger)this.countMap.putIfAbsent(object0, atomicInteger1);
                if(atomicInteger0 == null) {
                    return 0;
                }
            }
            int v1;
            while((v1 = atomicInteger0.get()) != 0) {
                try {
                    if(atomicInteger0.compareAndSet(v1, d.checkedAdd(v1, v))) {
                        return v1;
                    }
                    continue;
                }
                catch(ArithmeticException unused_ex) {
                    throw new IllegalArgumentException("Overflow adding " + v + " occurrences to a count of " + v1);
                }
            }
            AtomicInteger atomicInteger2 = new AtomicInteger(v);
        }
        while(this.countMap.putIfAbsent(object0, atomicInteger2) != null && !this.countMap.replace(object0, atomicInteger0, atomicInteger2));
        return 0;
    }

    @Override  // com.google.common.collect.K
    public void clear() {
        this.countMap.clear();
    }

    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return super.contains(object0);
    }

    @Override  // com.google.common.collect.K
    public int count(Object object0) {
        AtomicInteger atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
        return atomicInteger0 == null ? 0 : atomicInteger0.get();
    }

    public static ConcurrentHashMultiset create() {
        return new ConcurrentHashMultiset(new ConcurrentHashMap());
    }

    public static ConcurrentHashMultiset create(Iterable iterable0) {
        ConcurrentHashMultiset concurrentHashMultiset0 = ConcurrentHashMultiset.create();
        D2.addAll(concurrentHashMultiset0, iterable0);
        return concurrentHashMultiset0;
    }

    public static ConcurrentHashMultiset create(ConcurrentMap concurrentMap0) {
        return new ConcurrentHashMultiset(concurrentMap0);
    }

    @Override  // com.google.common.collect.K
    public Set createElementSet() {
        return new y0(this.countMap.keySet());
    }

    @Override  // com.google.common.collect.K
    @Deprecated
    public Set createEntrySet() {
        return new B0(this);
    }

    @Override  // com.google.common.collect.K
    public int distinctElements() {
        return this.countMap.size();
    }

    @Override  // com.google.common.collect.K
    public Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.K
    public Set elementSet() {
        return super.elementSet();
    }

    @Override  // com.google.common.collect.K
    public Iterator entryIterator() {
        return new A0(this, new z0(this));
    }

    @Override  // com.google.common.collect.K
    public Set entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override  // com.google.common.collect.j5
    public Iterator iterator() {
        return y5.c(this);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        ConcurrentMap concurrentMap0 = (ConcurrentMap)objectInputStream0.readObject();
        C0.a.d(this, concurrentMap0);
    }

    @Override  // com.google.common.collect.K
    public int remove(Object object0, int v) {
        if(v == 0) {
            return this.count(object0);
        }
        V6.h(v, "occurrences");
        AtomicInteger atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
        if(atomicInteger0 == null) {
            return 0;
        }
        int v1;
        while((v1 = atomicInteger0.get()) != 0) {
            int v2 = Math.max(0, v1 - v);
            if(atomicInteger0.compareAndSet(v1, v2)) {
                if(v2 == 0) {
                    this.countMap.remove(object0, atomicInteger0);
                }
                return v1;
            }
        }
        return 0;
    }

    public boolean removeExactly(Object object0, int v) {
        if(v == 0) {
            return true;
        }
        V6.h(v, "occurrences");
        AtomicInteger atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
        if(atomicInteger0 == null) {
            return false;
        }
        do {
            int v1 = atomicInteger0.get();
            if(v1 < v) {
                return false;
            }
            int v2 = v1 - v;
        }
        while(!atomicInteger0.compareAndSet(v1, v2));
        if(v2 == 0) {
            this.countMap.remove(object0, atomicInteger0);
        }
        return true;
    }

    @Override  // com.google.common.collect.K
    public int setCount(Object object0, int v) {
        int v1;
        AtomicInteger atomicInteger0;
        j0.checkNotNull(object0);
        V6.f(v, "count");
        while(true) {
            atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
            if(atomicInteger0 == null) {
                if(v == 0) {
                    return 0;
                }
                AtomicInteger atomicInteger1 = new AtomicInteger(v);
                atomicInteger0 = (AtomicInteger)this.countMap.putIfAbsent(object0, atomicInteger1);
                if(atomicInteger0 == null) {
                    return 0;
                }
            }
        label_10:
            v1 = atomicInteger0.get();
            if(v1 != 0) {
                break;
            }
            if(v == 0) {
                return 0;
            }
            AtomicInteger atomicInteger2 = new AtomicInteger(v);
            if(this.countMap.putIfAbsent(object0, atomicInteger2) != null && !this.countMap.replace(object0, atomicInteger0, atomicInteger2)) {
                continue;
            }
            return 0;
        }
        if(!atomicInteger0.compareAndSet(v1, v)) {
            goto label_10;
        }
        if(v == 0) {
            this.countMap.remove(object0, atomicInteger0);
        }
        return v1;
    }

    @Override  // com.google.common.collect.K
    public boolean setCount(Object object0, int v, int v1) {
        j0.checkNotNull(object0);
        V6.f(v, "oldCount");
        V6.f(v1, "newCount");
        AtomicInteger atomicInteger0 = (AtomicInteger)T4.h(this.countMap, object0);
        if(atomicInteger0 == null) {
            if(v != 0) {
                return false;
            }
            if(v1 == 0) {
                return true;
            }
            AtomicInteger atomicInteger1 = new AtomicInteger(v1);
            return this.countMap.putIfAbsent(object0, atomicInteger1) == null;
        }
        int v2 = atomicInteger0.get();
        if(v2 == v) {
            if(v2 == 0) {
                if(v1 == 0) {
                    this.countMap.remove(object0, atomicInteger0);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(v1);
                return this.countMap.putIfAbsent(object0, atomicInteger2) == null || this.countMap.replace(object0, atomicInteger0, atomicInteger2);
            }
            if(atomicInteger0.compareAndSet(v2, v1)) {
                if(v1 == 0) {
                    this.countMap.remove(object0, atomicInteger0);
                }
                return true;
            }
        }
        return false;
    }

    @Override  // com.google.common.collect.j5
    public int size() {
        long v = 0L;
        for(Object object0: this.countMap.values()) {
            v += (long)((AtomicInteger)object0).get();
        }
        return l.saturatedCast(v);
    }

    private List snapshot() {
        List list0 = p3.newArrayListWithExpectedSize(this.size());
        for(Object object0: this.entrySet()) {
            Object object1 = ((i5)object0).getElement();
            for(int v = ((i5)object0).getCount(); v > 0; --v) {
                list0.add(object1);
            }
        }
        return list0;
    }

    @Override
    public Object[] toArray() {
        return this.snapshot().toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return this.snapshot().toArray(arr_object);
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.countMap);
    }
}

