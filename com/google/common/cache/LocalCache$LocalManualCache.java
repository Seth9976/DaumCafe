package com.google.common.cache;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.V1;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;

class LocalCache.LocalManualCache implements c, Serializable {
    final k0 localCache;
    private static final long serialVersionUID = 1L;

    public LocalCache.LocalManualCache(g g0) {
        this(new k0(g0, null));
    }

    private LocalCache.LocalManualCache(k0 k00) {
        super();
        this.localCache = k00;
    }

    public LocalCache.LocalManualCache(k0 k00, z z0) {
        this(k00);
    }

    @Override  // com.google.common.cache.c
    public ConcurrentMap asMap() {
        return this.localCache;
    }

    @Override  // com.google.common.cache.c
    public void cleanUp() {
        this.localCache.cleanUp();
    }

    @Override  // com.google.common.cache.c
    public Object get(Object object0, Callable callable0) {
        j0.checkNotNull(callable0);
        N n0 = new N(callable0);
        this.localCache.getClass();
        Object object1 = j0.checkNotNull(object0);
        int v = this.localCache.e(object1);
        return this.localCache.j(v).get(object0, v, n0);
    }

    @Override  // com.google.common.cache.c
    public ImmutableMap getAllPresent(Iterable iterable0) {
        k0 k00 = this.localCache;
        k00.getClass();
        V1 v10 = ImmutableMap.builder();
        int v = 0;
        int v1 = 0;
        for(Object object0: iterable0) {
            Object object1 = k00.get(object0);
            if(object1 == null) {
                ++v1;
            }
            else {
                v10.put(object0, object1);
                ++v;
            }
        }
        k00.s.recordHits(v);
        k00.s.recordMisses(v1);
        return v10.buildKeepingLast();
    }

    @Override  // com.google.common.cache.c
    public Object getIfPresent(Object object0) {
        return this.localCache.getIfPresent(object0);
    }

    @Override  // com.google.common.cache.c
    public void invalidate(Object object0) {
        j0.checkNotNull(object0);
        this.localCache.remove(object0);
    }

    @Override  // com.google.common.cache.c
    public void invalidateAll() {
        this.localCache.clear();
    }

    @Override  // com.google.common.cache.c
    public void invalidateAll(Iterable iterable0) {
        k0 k00 = this.localCache;
        k00.getClass();
        for(Object object0: iterable0) {
            k00.remove(object0);
        }
    }

    @Override  // com.google.common.cache.c
    public void put(Object object0, Object object1) {
        this.localCache.put(object0, object1);
    }

    @Override  // com.google.common.cache.c
    public void putAll(Map map0) {
        this.localCache.putAll(map0);
    }

    @Override  // com.google.common.cache.c
    public long size() {
        LocalCache.Segment[] arr_localCache$Segment = this.localCache.d;
        long v = 0L;
        for(int v1 = 0; v1 < arr_localCache$Segment.length; ++v1) {
            v += (long)Math.max(0, arr_localCache$Segment[v1].count);
        }
        return v;
    }

    @Override  // com.google.common.cache.c
    public w stats() {
        a a0 = new a();
        a0.incrementBy(this.localCache.s);
        LocalCache.Segment[] arr_localCache$Segment = this.localCache.d;
        for(int v = 0; v < arr_localCache$Segment.length; ++v) {
            a0.incrementBy(arr_localCache$Segment[v].statsCounter);
        }
        return a0.snapshot();
    }

    public Object writeReplace() {
        return new LocalCache.ManualSerializationProxy(this.localCache);
    }
}

