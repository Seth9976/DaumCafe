package com.google.common.util.concurrent;

import com.google.common.base.j0;
import com.google.common.collect.T4;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public final class AtomicLongMap implements Serializable {
    private transient Map asMap;
    private final ConcurrentHashMap map;

    private AtomicLongMap(ConcurrentHashMap concurrentHashMap0) {
        super();
        this.map = (ConcurrentHashMap)j0.checkNotNull(concurrentHashMap0);
    }

    public long addAndGet(Object object0, long v) {
        long v1;
        while(true) {
            AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
            if(atomicLong0 == null) {
                AtomicLong atomicLong1 = new AtomicLong(v);
                atomicLong0 = (AtomicLong)this.map.putIfAbsent(object0, atomicLong1);
                if(atomicLong0 == null) {
                    return v;
                }
            }
        label_6:
            v1 = atomicLong0.get();
            if(v1 != 0L) {
                break;
            }
            AtomicLong atomicLong2 = new AtomicLong(v);
            if(!this.map.replace(object0, atomicLong0, atomicLong2)) {
                continue;
            }
            return v;
        }
        long v2 = v1 + v;
        if(!atomicLong0.compareAndSet(v1, v2)) {
            goto label_6;
        }
        return v2;
    }

    public Map asMap() {
        Map map0 = this.asMap;
        if(map0 == null) {
            map0 = this.createAsMap();
            this.asMap = map0;
        }
        return map0;
    }

    public void clear() {
        this.map.clear();
    }

    public boolean containsKey(Object object0) {
        return this.map.containsKey(object0);
    }

    public static AtomicLongMap create() {
        return new AtomicLongMap(new ConcurrentHashMap());
    }

    public static AtomicLongMap create(Map map0) {
        AtomicLongMap atomicLongMap0 = AtomicLongMap.create();
        atomicLongMap0.putAll(map0);
        return atomicLongMap0;
    }

    private Map createAsMap() {
        C c0 = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
        return Collections.unmodifiableMap(T4.transformValues(this.map, c0));
    }

    public long decrementAndGet(Object object0) {
        return this.addAndGet(object0, -1L);
    }

    public long get(Object object0) {
        AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
        return atomicLong0 == null ? 0L : atomicLong0.get();
    }

    public long getAndAdd(Object object0, long v) {
        long v1;
        while(true) {
            AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
            if(atomicLong0 == null) {
                AtomicLong atomicLong1 = new AtomicLong(v);
                atomicLong0 = (AtomicLong)this.map.putIfAbsent(object0, atomicLong1);
                if(atomicLong0 == null) {
                    return 0L;
                }
            }
        label_6:
            v1 = atomicLong0.get();
            if(v1 != 0L) {
                break;
            }
            AtomicLong atomicLong2 = new AtomicLong(v);
            if(!this.map.replace(object0, atomicLong0, atomicLong2)) {
                continue;
            }
            return 0L;
        }
        if(!atomicLong0.compareAndSet(v1, v1 + v)) {
            goto label_6;
        }
        return v1;
    }

    public long getAndDecrement(Object object0) {
        return this.getAndAdd(object0, -1L);
    }

    public long getAndIncrement(Object object0) {
        return this.getAndAdd(object0, 1L);
    }

    public long incrementAndGet(Object object0) {
        return this.addAndGet(object0, 1L);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public long put(Object object0, long v) {
        long v1;
        while(true) {
            AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
            if(atomicLong0 == null) {
                AtomicLong atomicLong1 = new AtomicLong(v);
                atomicLong0 = (AtomicLong)this.map.putIfAbsent(object0, atomicLong1);
                if(atomicLong0 == null) {
                    return 0L;
                }
            }
        label_6:
            v1 = atomicLong0.get();
            if(v1 != 0L) {
                break;
            }
            AtomicLong atomicLong2 = new AtomicLong(v);
            if(!this.map.replace(object0, atomicLong0, atomicLong2)) {
                continue;
            }
            return 0L;
        }
        if(!atomicLong0.compareAndSet(v1, v)) {
            goto label_6;
        }
        return v1;
    }

    public void putAll(Map map0) {
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((long)(((Long)((Map.Entry)object0).getValue()))));
        }
    }

    public long putIfAbsent(Object object0, long v) {
        long v1;
        while(true) {
            AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
            if(atomicLong0 == null) {
                AtomicLong atomicLong1 = new AtomicLong(v);
                atomicLong0 = (AtomicLong)this.map.putIfAbsent(object0, atomicLong1);
                if(atomicLong0 == null) {
                    return 0L;
                }
            }
            v1 = atomicLong0.get();
            if(v1 != 0L) {
                break;
            }
            AtomicLong atomicLong2 = new AtomicLong(v);
            if(this.map.replace(object0, atomicLong0, atomicLong2)) {
                return 0L;
            }
        }
        return v1;
    }

    public long remove(Object object0) {
        long v;
        AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
        if(atomicLong0 == null) {
            return 0L;
        }
        do {
            v = atomicLong0.get();
        }
        while(v != 0L && !atomicLong0.compareAndSet(v, 0L));
        this.map.remove(object0, atomicLong0);
        return v;
    }

    public boolean remove(Object object0, long v) {
        AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
        if(atomicLong0 == null) {
            return false;
        }
        long v1 = atomicLong0.get();
        if(v1 != v) {
            return false;
        }
        if(v1 != 0L && !atomicLong0.compareAndSet(v1, 0L)) {
            return false;
        }
        this.map.remove(object0, atomicLong0);
        return true;
    }

    public void removeAllZeros() {
        Iterator iterator0 = this.map.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            AtomicLong atomicLong0 = (AtomicLong)((Map.Entry)object0).getValue();
            if(atomicLong0 != null && atomicLong0.get() == 0L) {
                iterator0.remove();
            }
        }
    }

    public boolean removeIfZero(Object object0) {
        return this.remove(object0, 0L);
    }

    public boolean replace(Object object0, long v, long v1) {
        if(Long.compare(v, 0L) == 0) {
            return this.putIfAbsent(object0, v1) == 0L;
        }
        AtomicLong atomicLong0 = (AtomicLong)this.map.get(object0);
        return atomicLong0 == null ? false : atomicLong0.compareAndSet(v, v1);
    }

    public int size() {
        return this.map.size();
    }

    public long sum() {
        long v = 0L;
        for(Object object0: this.map.values()) {
            v += ((AtomicLong)object0).get();
        }
        return v;
    }

    @Override
    public String toString() {
        return this.map.toString();
    }
}

