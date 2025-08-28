package com.google.common.cache;

import com.google.common.base.C0;
import com.google.common.base.L0;
import com.google.common.base.P;
import com.google.common.base.c0;
import com.google.common.base.j0;
import com.google.common.collect.S2;
import com.google.common.primitives.l;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;

public final class k0 extends AbstractMap implements ConcurrentMap {
    public final int b;
    public final int c;
    public final LocalCache.Segment[] d;
    public final int e;
    public final P f;
    public final P g;
    public final LocalCache.Strength h;
    public final LocalCache.Strength i;
    public final long j;
    public final t0 k;
    public final long l;
    public final long m;
    public final long n;
    public final AbstractQueue o;
    public final q0 p;
    public final L0 q;
    public final LocalCache.EntryFactory r;
    public final b s;
    public final v t;
    public K u;
    public Y v;
    public H w;
    public static final Logger x;
    public static final z y;
    public static final A z;

    static {
        k0.x = Logger.getLogger(k0.class.getName());
        k0.y = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        k0.z = new A();
    }

    public k0(g g0, v v0) {
        super();
        long v1;
        this.e = Math.min((g0.c == -1 ? 4 : g0.c), 0x10000);
        LocalCache.Strength localCache$Strength0 = (LocalCache.Strength)c0.firstNonNull(g0.g, LocalCache.Strength.STRONG);
        this.h = localCache$Strength0;
        this.i = (LocalCache.Strength)c0.firstNonNull(g0.h, LocalCache.Strength.STRONG);
        this.f = (P)c0.firstNonNull(g0.l, ((LocalCache.Strength)c0.firstNonNull(g0.g, LocalCache.Strength.STRONG)).defaultEquivalence());
        this.g = (P)c0.firstNonNull(g0.m, ((LocalCache.Strength)c0.firstNonNull(g0.h, LocalCache.Strength.STRONG)).defaultEquivalence());
        if(g0.i == 0L || g0.j == 0L) {
            v1 = 0L;
        }
        else if(g0.f == null) {
            v1 = g0.d;
        }
        else {
            v1 = g0.e;
        }
        this.j = v1;
        CacheBuilder.OneWeigher cacheBuilder$OneWeigher0 = CacheBuilder.OneWeigher.INSTANCE;
        t0 t00 = (t0)c0.firstNonNull(g0.f, cacheBuilder$OneWeigher0);
        this.k = t00;
        this.l = g0.j == -1L ? 0L : g0.j;
        this.m = g0.i == -1L ? 0L : g0.i;
        long v2 = g0.k == -1L ? 0L : g0.k;
        this.n = v2;
        q0 q00 = (q0)c0.firstNonNull(g0.n, CacheBuilder.NullListener.INSTANCE);
        this.p = q00;
        A a0 = q00 == CacheBuilder.NullListener.INSTANCE ? k0.z : new ConcurrentLinkedQueue();
        this.o = a0;
        int v3 = 0;
        int v4 = 1;
        boolean z = this.d() || v2 > 0L || this.c();
        L0 l00 = g0.o;
        if(l00 == null) {
            L0 l01 = z ? L0.systemTicker() : g.t;
            l00 = l01;
        }
        this.q = l00;
        this.r = LocalCache.EntryFactory.getFactory(localCache$Strength0, this.c() || this.b() || this.c(), this.d() || this.d() || v2 > 0L);
        this.s = (b)g0.p.get();
        this.t = v0;
        int v5 = g0.b == -1 ? 16 : g0.b;
        int v6 = !this.b() || t00 != cacheBuilder$OneWeigher0 ? Math.min(v5, 0x40000000) : ((int)Math.min(Math.min(v5, 0x40000000), v1));
        int v7 = 0;
        int v8;
        for(v8 = 1; v8 < this.e && (!this.b() || ((long)(v8 * 20)) <= this.j); v8 <<= 1) {
            ++v7;
        }
        this.c = 0x20 - v7;
        this.b = v8 - 1;
        this.d = new LocalCache.Segment[v8];
        int v9 = v6 / v8;
        if(v9 * v8 < v6) {
            ++v9;
        }
        while(v4 < v9) {
            v4 <<= 1;
        }
        if(this.b()) {
            long v10 = this.j / ((long)v8) + 1L;
            long v11 = this.j % ((long)v8);
            while(true) {
                LocalCache.Segment[] arr_localCache$Segment = this.d;
                if(v3 >= arr_localCache$Segment.length) {
                    break;
                }
                if(((long)v3) == v11) {
                    --v10;
                }
                arr_localCache$Segment[v3] = new LocalCache.Segment(this, v4, v10, ((b)g0.p.get()));
                ++v3;
            }
        }
        else {
            while(true) {
                LocalCache.Segment[] arr_localCache$Segment1 = this.d;
                if(v3 >= arr_localCache$Segment1.length) {
                    break;
                }
                arr_localCache$Segment1[v3] = new LocalCache.Segment(this, v4, -1L, ((b)g0.p.get()));
                ++v3;
            }
        }
    }

    public static ArrayList a(AbstractCollection abstractCollection0) {
        ArrayList arrayList0 = new ArrayList(abstractCollection0.size());
        S2.addAll(arrayList0, abstractCollection0.iterator());
        return arrayList0;
    }

    public final boolean b() {
        return this.j >= 0L;
    }

    public final boolean c() {
        return this.l > 0L;
    }

    public void cleanUp() {
        LocalCache.Segment[] arr_localCache$Segment = this.d;
        for(int v = 0; v < arr_localCache$Segment.length; ++v) {
            arr_localCache$Segment[v].cleanUp();
        }
    }

    @Override
    public void clear() {
        LocalCache.Segment[] arr_localCache$Segment = this.d;
        for(int v = 0; v < arr_localCache$Segment.length; ++v) {
            arr_localCache$Segment[v].clear();
        }
    }

    @Override
    public boolean containsKey(Object object0) {
        if(object0 == null) {
            return false;
        }
        int v = this.e(object0);
        return this.j(v).containsKey(object0, v);
    }

    @Override
    public boolean containsValue(Object object0) {
        if(object0 == null) {
            return false;
        }
        long v = this.q.read();
        LocalCache.Segment[] arr_localCache$Segment = this.d;
        int v2 = 0;
        for(long v1 = -1L; v2 < 3; v1 = v3) {
            long v3 = 0L;
            for(int v4 = 0; v4 < arr_localCache$Segment.length; ++v4) {
                LocalCache.Segment localCache$Segment0 = arr_localCache$Segment[v4];
                AtomicReferenceArray atomicReferenceArray0 = localCache$Segment0.table;
                for(int v5 = 0; v5 < atomicReferenceArray0.length(); ++v5) {
                    for(p0 p00 = (p0)atomicReferenceArray0.get(v5); p00 != null; p00 = p00.getNext()) {
                        Object object1 = localCache$Segment0.getLiveValue(p00, v);
                        if(object1 != null && this.g.equivalent(object0, object1)) {
                            return true;
                        }
                    }
                }
                v3 += (long)localCache$Segment0.modCount;
            }
            if(v3 == v1) {
                break;
            }
            ++v2;
        }
        return false;
    }

    public final boolean d() {
        return this.m > 0L;
    }

    public final int e(Object object0) {
        int v = this.f.hash(object0);
        int v1 = v + (v << 15 ^ 0xFFFFCD7D);
        int v2 = v1 ^ v1 >>> 10;
        int v3 = v2 + (v2 << 3);
        int v4 = 0x4005 * (v3 ^ v3 >>> 6);
        return v4 >>> 16 ^ v4;
    }

    @Override
    public Set entrySet() {
        H h0 = this.w;
        if(h0 == null) {
            h0 = new H(this);
            this.w = h0;
        }
        return h0;
    }

    @Override
    public Object get(Object object0) {
        if(object0 == null) {
            return null;
        }
        int v = this.e(object0);
        return this.j(v).get(object0, v);
    }

    public Object getIfPresent(Object object0) {
        int v = this.e(j0.checkNotNull(object0));
        Object object1 = this.j(v).get(object0, v);
        b b0 = this.s;
        if(object1 == null) {
            b0.recordMisses(1);
            return null;
        }
        b0.recordHits(1);
        return object1;
    }

    @Override
    public Object getOrDefault(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? object1 : object2;
    }

    public final boolean h(p0 p00, long v) {
        j0.checkNotNull(p00);
        return !this.c() || v - p00.getAccessTime() < this.l ? this.d() && v - p00.getWriteTime() >= this.m : true;
    }

    public final Map i(Set set0, v v0) {
        Map map0;
        b b0 = this.s;
        j0.checkNotNull(v0);
        j0.checkNotNull(set0);
        C0 c00 = C0.createStarted();
        boolean z = true;
        boolean z1 = false;
        try {
            try {
                map0 = v0.loadAll(set0);
                goto label_26;
            }
            catch(CacheLoader.UnsupportedLoadingOperationException cacheLoader$UnsupportedLoadingOperationException0) {
                try {
                    throw cacheLoader$UnsupportedLoadingOperationException0;
                }
                catch(Throwable throwable0) {
                }
            }
            catch(InterruptedException interruptedException0) {
                Thread.currentThread().interrupt();
                throw new ExecutionException(interruptedException0);
            }
            catch(RuntimeException runtimeException0) {
                throw new UncheckedExecutionException(runtimeException0);
            }
            catch(Exception exception0) {
                throw new ExecutionException(exception0);
            }
            catch(Error error0) {
                throw new ExecutionError(error0);
            }
        }
        catch(Throwable throwable0) {
            z = false;
        }
        if(!z) {
            b0.recordLoadException(c00.elapsed(TimeUnit.NANOSECONDS));
        }
        throw throwable0;
    label_26:
        if(map0 != null) {
            c00.stop();
            for(Object object0: map0.entrySet()) {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Map.Entry)object0).getValue();
                if(object1 != null && object2 != null) {
                    this.put(object1, object2);
                }
                else {
                    z1 = true;
                }
            }
            if(!z1) {
                b0.recordLoadSuccess(c00.elapsed(TimeUnit.NANOSECONDS));
                return map0;
            }
            b0.recordLoadException(c00.elapsed(TimeUnit.NANOSECONDS));
            String s = String.valueOf(v0);
            throw new CacheLoader.InvalidCacheLoadException(com.google.common.base.z.k(s.length() + 42, s, " returned null keys or values from loadAll"));
        }
        b0.recordLoadException(c00.elapsed(TimeUnit.NANOSECONDS));
        String s1 = String.valueOf(v0);
        throw new CacheLoader.InvalidCacheLoadException(com.google.common.base.z.k(s1.length() + 0x1F, s1, " returned null map from loadAll"));
    }

    @Override
    public boolean isEmpty() {
        LocalCache.Segment[] arr_localCache$Segment = this.d;
        long v = 0L;
        for(int v1 = 0; v1 < arr_localCache$Segment.length; ++v1) {
            if(arr_localCache$Segment[v1].count != 0) {
                return false;
            }
            v += (long)arr_localCache$Segment[v1].modCount;
        }
        if(Long.compare(v, 0L) != 0) {
            for(int v2 = 0; v2 < arr_localCache$Segment.length; ++v2) {
                if(arr_localCache$Segment[v2].count != 0) {
                    return false;
                }
                v -= (long)arr_localCache$Segment[v2].modCount;
            }
            return v == 0L;
        }
        return true;
    }

    public final LocalCache.Segment j(int v) {
        return this.d[v >>> this.c & this.b];
    }

    @Override
    public Set keySet() {
        K k0 = this.u;
        if(k0 == null) {
            k0 = new K(this);
            this.u = k0;
        }
        return k0;
    }

    @Override
    public Object put(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        int v = this.e(object0);
        return this.j(v).put(object0, v, object1, false);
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
        int v = this.e(object0);
        return this.j(v).put(object0, v, object1, true);
    }

    @Override
    public Object remove(Object object0) {
        if(object0 == null) {
            return null;
        }
        int v = this.e(object0);
        return this.j(v).remove(object0, v);
    }

    @Override
    public boolean remove(Object object0, Object object1) {
        if(object0 != null && object1 != null) {
            int v = this.e(object0);
            return this.j(v).remove(object0, v, object1);
        }
        return false;
    }

    @Override
    public Object replace(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        int v = this.e(object0);
        return this.j(v).replace(object0, v, object1);
    }

    @Override
    public boolean replace(Object object0, Object object1, Object object2) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object2);
        if(object1 == null) {
            return false;
        }
        int v = this.e(object0);
        return this.j(v).replace(object0, v, object1, object2);
    }

    @Override
    public int size() {
        LocalCache.Segment[] arr_localCache$Segment = this.d;
        long v = 0L;
        for(int v1 = 0; v1 < arr_localCache$Segment.length; ++v1) {
            v += (long)Math.max(0, arr_localCache$Segment[v1].count);
        }
        return l.saturatedCast(v);
    }

    @Override
    public Collection values() {
        Y y0 = this.v;
        if(y0 == null) {
            y0 = new Y(this);
            this.v = y0;
        }
        return y0;
    }
}

