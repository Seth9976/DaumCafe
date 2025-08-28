package com.google.common.cache;

import com.google.common.base.E0;
import com.google.common.base.H0;
import com.google.common.base.L0;
import com.google.common.base.P;
import com.google.common.base.b0;
import com.google.common.base.c0;
import com.google.common.base.j0;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class g {
    public boolean a;
    public int b;
    public int c;
    public long d;
    public long e;
    public t0 f;
    public LocalCache.Strength g;
    public LocalCache.Strength h;
    public long i;
    public long j;
    public long k;
    public P l;
    public P m;
    public q0 n;
    public L0 o;
    public E0 p;
    public static final E0 q;
    public static final w r;
    public static final e s;
    public static final f t;
    public static final Logger u;

    static {
        g.q = H0.ofInstance(new d());  // 初始化器: Ljava/lang/Object;-><init>()V
        g.r = new w(0L, 0L, 0L, 0L, 0L, 0L);
        g.s = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.t = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
        g.u = Logger.getLogger(g.class.getName());
    }

    public final void a() {
        boolean z = false;
        if(this.f == null) {
            if(this.e == -1L) {
                z = true;
            }
            j0.checkState(z, "maximumWeight requires weigher");
            return;
        }
        if(this.a) {
            if(this.e != -1L) {
                z = true;
            }
            j0.checkState(z, "weigher requires maximumWeight");
            return;
        }
        if(this.e == -1L) {
            g.u.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public final void b(LocalCache.Strength localCache$Strength0) {
        j0.checkState(this.h == null, "Value strength was already set to %s", this.h);
        this.h = (LocalCache.Strength)j0.checkNotNull(localCache$Strength0);
    }

    public c build() {
        this.a();
        j0.checkState(this.k == -1L, "refreshAfterWrite requires a LoadingCache");
        return new LocalCache.LocalManualCache(this);
    }

    public y build(v v0) {
        this.a();
        return new LocalCache.LocalLoadingCache(this, v0);
    }

    public g concurrencyLevel(int v) {
        boolean z = false;
        j0.checkState(this.c == -1, "concurrency level was already set to %s", this.c);
        if(v > 0) {
            z = true;
        }
        j0.checkArgument(z);
        this.c = v;
        return this;
    }

    public g expireAfterAccess(long v, TimeUnit timeUnit0) {
        boolean z = false;
        j0.checkState(Long.compare(this.j, -1L) == 0, "expireAfterAccess was already set to %s ns", this.j);
        if(v >= 0L) {
            z = true;
        }
        j0.checkArgument(z, "duration cannot be negative: %s %s", v, timeUnit0);
        this.j = timeUnit0.toNanos(v);
        return this;
    }

    public g expireAfterWrite(long v, TimeUnit timeUnit0) {
        boolean z = false;
        j0.checkState(Long.compare(this.i, -1L) == 0, "expireAfterWrite was already set to %s ns", this.i);
        if(v >= 0L) {
            z = true;
        }
        j0.checkArgument(z, "duration cannot be negative: %s %s", v, timeUnit0);
        this.i = timeUnit0.toNanos(v);
        return this;
    }

    public static g from(s s0) {
        s0.getClass();
        g g0 = g.newBuilder();
        Integer integer0 = s0.a;
        if(integer0 != null) {
            g0.initialCapacity(((int)integer0));
        }
        Long long0 = s0.b;
        if(long0 != null) {
            g0.maximumSize(((long)long0));
        }
        Long long1 = s0.c;
        if(long1 != null) {
            g0.maximumWeight(((long)long1));
        }
        Integer integer1 = s0.d;
        if(integer1 != null) {
            g0.concurrencyLevel(((int)integer1));
        }
        LocalCache.Strength localCache$Strength0 = s0.e;
        if(localCache$Strength0 != null) {
            if(h.a[localCache$Strength0.ordinal()] != 1) {
                throw new AssertionError();
            }
            g0.weakKeys();
        }
        LocalCache.Strength localCache$Strength1 = s0.f;
        if(localCache$Strength1 != null) {
            switch(h.a[localCache$Strength1.ordinal()]) {
                case 1: {
                    g0.weakValues();
                    break;
                }
                case 2: {
                    g0.softValues();
                    break;
                }
                default: {
                    throw new AssertionError();
                }
            }
        }
        if(s0.g != null && s0.g.booleanValue()) {
            g0.recordStats();
        }
        TimeUnit timeUnit0 = s0.i;
        if(timeUnit0 != null) {
            g0.expireAfterWrite(s0.h, timeUnit0);
        }
        TimeUnit timeUnit1 = s0.k;
        if(timeUnit1 != null) {
            g0.expireAfterAccess(s0.j, timeUnit1);
        }
        TimeUnit timeUnit2 = s0.m;
        if(timeUnit2 != null) {
            g0.refreshAfterWrite(s0.l, timeUnit2);
        }
        g0.a = false;
        return g0;
    }

    public static g from(String s) {
        return g.from(s.parse(s));
    }

    public g initialCapacity(int v) {
        boolean z = false;
        j0.checkState(this.b == -1, "initial capacity was already set to %s", this.b);
        if(v >= 0) {
            z = true;
        }
        j0.checkArgument(z);
        this.b = v;
        return this;
    }

    public g maximumSize(long v) {
        boolean z = false;
        j0.checkState(Long.compare(this.d, -1L) == 0, "maximum size was already set to %s", this.d);
        j0.checkState(this.e == -1L, "maximum weight was already set to %s", this.e);
        j0.checkState(this.f == null, "maximum size can not be combined with weigher");
        if(v >= 0L) {
            z = true;
        }
        j0.checkArgument(z, "maximum size must not be negative");
        this.d = v;
        return this;
    }

    public g maximumWeight(long v) {
        boolean z = false;
        j0.checkState(Long.compare(this.e, -1L) == 0, "maximum weight was already set to %s", this.e);
        j0.checkState(this.d == -1L, "maximum size was already set to %s", this.d);
        if(v >= 0L) {
            z = true;
        }
        j0.checkArgument(z, "maximum weight must not be negative");
        this.e = v;
        return this;
    }

    public static g newBuilder() {
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.a = true;
        g0.b = -1;
        g0.c = -1;
        g0.d = -1L;
        g0.e = -1L;
        g0.i = -1L;
        g0.j = -1L;
        g0.k = -1L;
        g0.p = g.q;
        return g0;
    }

    public g recordStats() {
        this.p = g.s;
        return this;
    }

    public g refreshAfterWrite(long v, TimeUnit timeUnit0) {
        j0.checkNotNull(timeUnit0);
        boolean z = false;
        j0.checkState(Long.compare(this.k, -1L) == 0, "refresh was already set to %s ns", this.k);
        if(v > 0L) {
            z = true;
        }
        j0.checkArgument(z, "duration must be positive: %s %s", v, timeUnit0);
        this.k = timeUnit0.toNanos(v);
        return this;
    }

    public g removalListener(q0 q00) {
        j0.checkState(this.n == null);
        this.n = (q0)j0.checkNotNull(q00);
        return this;
    }

    public g softValues() {
        this.b(LocalCache.Strength.SOFT);
        return this;
    }

    public g ticker(L0 l00) {
        j0.checkState(this.o == null);
        this.o = (L0)j0.checkNotNull(l00);
        return this;
    }

    @Override
    public String toString() {
        b0 b00 = c0.toStringHelper(this);
        int v = this.b;
        if(v != -1) {
            b00.add("initialCapacity", v);
        }
        int v1 = this.c;
        if(v1 != -1) {
            b00.add("concurrencyLevel", v1);
        }
        long v2 = this.d;
        if(v2 != -1L) {
            b00.add("maximumSize", v2);
        }
        long v3 = this.e;
        if(v3 != -1L) {
            b00.add("maximumWeight", v3);
        }
        long v4 = this.i;
        if(Long.compare(v4, -1L) != 0) {
            b00.add("expireAfterWrite", v4 + "ns");
        }
        long v5 = this.j;
        if(v5 != -1L) {
            b00.add("expireAfterAccess", v5 + "ns");
        }
        LocalCache.Strength localCache$Strength0 = this.g;
        if(localCache$Strength0 != null) {
            b00.add("keyStrength", com.google.common.base.c.toLowerCase(localCache$Strength0.toString()));
        }
        LocalCache.Strength localCache$Strength1 = this.h;
        if(localCache$Strength1 != null) {
            b00.add("valueStrength", com.google.common.base.c.toLowerCase(localCache$Strength1.toString()));
        }
        if(this.l != null) {
            b00.addValue("keyEquivalence");
        }
        if(this.m != null) {
            b00.addValue("valueEquivalence");
        }
        if(this.n != null) {
            b00.addValue("removalListener");
        }
        return b00.toString();
    }

    public g weakKeys() {
        j0.checkState(this.g == null, "Key strength was already set to %s", this.g);
        this.g = (LocalCache.Strength)j0.checkNotNull(LocalCache.Strength.WEAK);
        return this;
    }

    public g weakValues() {
        this.b(LocalCache.Strength.WEAK);
        return this;
    }

    public g weigher(t0 t00) {
        boolean z = false;
        j0.checkState(this.f == null);
        if(this.a) {
            long v = this.d;
            if(v == -1L) {
                z = true;
            }
            j0.checkState(z, "weigher can not be combined with maximum size", v);
        }
        this.f = (t0)j0.checkNotNull(t00);
        return this;
    }
}

