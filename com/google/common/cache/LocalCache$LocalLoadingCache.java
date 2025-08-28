package com.google.common.cache;

import com.google.common.base.j0;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.T4;
import com.google.common.collect.m6;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ExecutionException;

class LocalCache.LocalLoadingCache extends LocalCache.LocalManualCache implements y {
    private static final long serialVersionUID = 1L;

    public LocalCache.LocalLoadingCache(g g0, v v0) {
        super(new k0(g0, ((v)j0.checkNotNull(v0))), null);
    }

    @Override  // com.google.common.cache.y
    public final Object apply(Object object0) {
        return this.getUnchecked(object0);
    }

    @Override  // com.google.common.cache.y
    public Object get(Object object0) {
        Object object1 = j0.checkNotNull(object0);
        int v = this.localCache.e(object1);
        return this.localCache.j(v).get(object0, v, this.localCache.t);
    }

    @Override  // com.google.common.cache.y
    public ImmutableMap getAll(Iterable iterable0) {
        Iterator iterator2;
        ImmutableMap immutableMap0;
        k0 k00 = this.localCache;
        v v0 = k00.t;
        b b0 = k00.s;
        LinkedHashMap linkedHashMap0 = T4.newLinkedHashMap();
        LinkedHashSet linkedHashSet0 = m6.newLinkedHashSet();
        int v1 = 0;
        int v2 = 0;
        for(Object object0: iterable0) {
            Object object1 = k00.get(object0);
            if(!linkedHashMap0.containsKey(object0)) {
                linkedHashMap0.put(object0, object1);
                if(object1 == null) {
                    ++v2;
                    linkedHashSet0.add(object0);
                }
                else {
                    ++v1;
                }
            }
        }
        try {
            if(!linkedHashSet0.isEmpty()) {
                try {
                    Map map0 = k00.i(Collections.unmodifiableSet(linkedHashSet0), v0);
                    for(Object object2: linkedHashSet0) {
                        Object object3 = map0.get(object2);
                        if(object3 == null) {
                            throw new CacheLoader.InvalidCacheLoadException("loadAll failed to return a value for " + object2);
                        }
                        linkedHashMap0.put(object2, object3);
                    }
                }
                catch(CacheLoader.UnsupportedLoadingOperationException unused_ex) {
                    goto label_33;
                }
            }
            do {
                immutableMap0 = ImmutableMap.copyOf(linkedHashMap0);
                goto label_43;
                try {
                    goto label_40;
                }
                catch(CacheLoader.UnsupportedLoadingOperationException unused_ex) {
                }
            label_33:
                iterator2 = linkedHashSet0.iterator();
            label_34:
            }
            while(!iterator2.hasNext());
            Object object4 = iterator2.next();
            --v2;
            int v3 = k00.e(j0.checkNotNull(object4));
            linkedHashMap0.put(object4, k00.j(v3).get(object4, v3, v0));
            goto label_34;
        }
        catch(Throwable throwable0) {
        }
    label_40:
        b0.recordHits(v1);
        b0.recordMisses(v2);
        throw throwable0;
    label_43:
        b0.recordHits(v1);
        b0.recordMisses(v2);
        return immutableMap0;
    }

    @Override  // com.google.common.cache.y
    public Object getUnchecked(Object object0) {
        try {
            return this.get(object0);
        }
        catch(ExecutionException executionException0) {
            throw new UncheckedExecutionException(executionException0.getCause());
        }
    }

    @Override  // com.google.common.cache.y
    public void refresh(Object object0) {
        this.localCache.getClass();
        Object object1 = j0.checkNotNull(object0);
        int v = this.localCache.e(object1);
        this.localCache.j(v).refresh(object0, v, this.localCache.t, false);
    }

    @Override  // com.google.common.cache.LocalCache$LocalManualCache
    public Object writeReplace() {
        return new LocalCache.LoadingSerializationProxy(this.localCache);
    }
}

