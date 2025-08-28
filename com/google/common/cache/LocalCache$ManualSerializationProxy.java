package com.google.common.cache;

import com.google.common.base.L0;
import com.google.common.base.P;
import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

class LocalCache.ManualSerializationProxy extends x implements Serializable {
    final int concurrencyLevel;
    transient c delegate;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final P keyEquivalence;
    final LocalCache.Strength keyStrength;
    final v loader;
    final long maxWeight;
    final q0 removalListener;
    private static final long serialVersionUID = 1L;
    final L0 ticker;
    final P valueEquivalence;
    final LocalCache.Strength valueStrength;
    final t0 weigher;

    private LocalCache.ManualSerializationProxy(LocalCache.Strength localCache$Strength0, LocalCache.Strength localCache$Strength1, P p0, P p1, long v, long v1, long v2, t0 t00, int v3, q0 q00, L0 l00, v v4) {
        super();
        this.keyStrength = localCache$Strength0;
        this.valueStrength = localCache$Strength1;
        this.keyEquivalence = p0;
        this.valueEquivalence = p1;
        this.expireAfterWriteNanos = v;
        this.expireAfterAccessNanos = v1;
        this.maxWeight = v2;
        this.weigher = t00;
        this.concurrencyLevel = v3;
        this.removalListener = q00;
        if(l00 == L0.systemTicker() || l00 == g.t) {
            l00 = null;
        }
        this.ticker = l00;
        this.loader = v4;
    }

    public LocalCache.ManualSerializationProxy(k0 k00) {
        this(k00.h, k00.i, k00.f, k00.g, k00.m, k00.l, k00.j, k00.k, k00.e, k00.p, k00.q, k00.t);
    }

    @Override  // com.google.common.cache.x
    public c delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.delegate = this.recreateCacheBuilder().build();
    }

    private Object readResolve() {
        return this.delegate;
    }

    public g recreateCacheBuilder() {
        g g0 = g.newBuilder();
        boolean z = true;
        j0.checkState(g0.g == null, "Key strength was already set to %s", g0.g);
        g0.g = (LocalCache.Strength)j0.checkNotNull(this.keyStrength);
        g0.b(this.valueStrength);
        j0.checkState(g0.l == null, "key equivalence was already set to %s", g0.l);
        g0.l = (P)j0.checkNotNull(this.keyEquivalence);
        P p0 = this.valueEquivalence;
        P p1 = g0.m;
        if(p1 != null) {
            z = false;
        }
        j0.checkState(z, "value equivalence was already set to %s", p1);
        g0.m = (P)j0.checkNotNull(p0);
        g g1 = g0.concurrencyLevel(this.concurrencyLevel).removalListener(this.removalListener);
        g1.a = false;
        long v = this.expireAfterWriteNanos;
        if(v > 0L) {
            g1.expireAfterWrite(v, TimeUnit.NANOSECONDS);
        }
        long v1 = this.expireAfterAccessNanos;
        if(v1 > 0L) {
            g1.expireAfterAccess(v1, TimeUnit.NANOSECONDS);
        }
        t0 t00 = this.weigher;
        if(t00 == CacheBuilder.OneWeigher.INSTANCE) {
            long v3 = this.maxWeight;
            if(v3 != -1L) {
                g1.maximumSize(v3);
            }
        }
        else {
            g1.weigher(t00);
            long v2 = this.maxWeight;
            if(v2 != -1L) {
                g1.maximumWeight(v2);
            }
        }
        L0 l00 = this.ticker;
        if(l00 != null) {
            g1.ticker(l00);
        }
        return g1;
    }
}

