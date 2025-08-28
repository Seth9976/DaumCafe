package com.google.common.cache;

import com.google.common.base.A0;
import com.google.common.base.c0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.TimeUnit;

public final class s {
    public Integer a;
    public Long b;
    public Long c;
    public Integer d;
    public LocalCache.Strength e;
    public LocalCache.Strength f;
    public Boolean g;
    public long h;
    public TimeUnit i;
    public long j;
    public TimeUnit k;
    public long l;
    public TimeUnit m;
    public final String n;
    public static final A0 o;
    public static final A0 p;
    public static final ImmutableMap q;

    static {
        s.o = A0.on(',').trimResults();
        s.p = A0.on('=').trimResults();
        s.q = ImmutableMap.builder().put("initialCapacity", new j(1)).put("maximumSize", new o(0)).put("maximumWeight", new o(1)).put("concurrencyLevel", new j(0)).put("weakKeys", new m(LocalCache.Strength.WEAK)).put("softValues", new r(LocalCache.Strength.SOFT)).put("weakValues", new r(LocalCache.Strength.WEAK)).put("recordStats", new p()).put("expireAfterAccess", new i(0)).put("expireAfterWrite", new i(2)).put("refreshAfterWrite", new i(1)).put("refreshInterval", new i(1)).buildOrThrow();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public s(String s) {
        super();
        this.n = s;
    }

    public static Long a(long v, TimeUnit timeUnit0) {
        return timeUnit0 == null ? null : timeUnit0.toNanos(v);
    }

    public static s disableCaching() {
        return s.parse("maximumSize=0");
    }

    // 去混淆评级： 低(36)
    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof s ? d0.equal(this.a, ((s)object0).a) && d0.equal(this.b, ((s)object0).b) && d0.equal(this.c, ((s)object0).c) && d0.equal(this.d, ((s)object0).d) && d0.equal(this.e, ((s)object0).e) && d0.equal(this.f, ((s)object0).f) && d0.equal(this.g, ((s)object0).g) && d0.equal(s.a(this.h, this.i), s.a(((s)object0).h, ((s)object0).i)) && d0.equal(s.a(this.j, this.k), s.a(((s)object0).j, ((s)object0).k)) && d0.equal(s.a(this.l, this.m), s.a(((s)object0).l, ((s)object0).m)) : false;
    }

    @Override
    public int hashCode() {
        return d0.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, s.a(this.h, this.i), s.a(this.j, this.k), s.a(this.l, this.m)});
    }

    public static s parse(String s) {
        s s1 = new s(s);
        if(!s.isEmpty()) {
            for(Object object0: s.o.split(s)) {
                ImmutableList immutableList0 = ImmutableList.copyOf(s.p.split(((String)object0)));
                j0.checkArgument(!immutableList0.isEmpty(), "blank key-value pair");
                boolean z = false;
                j0.checkArgument(immutableList0.size() <= 2, "key-value pair %s with more than one equals sign", ((String)object0));
                String s2 = (String)immutableList0.get(0);
                q q0 = (q)s.q.get(s2);
                if(q0 != null) {
                    z = true;
                }
                j0.checkArgument(z, "unknown key %s", s2);
                q0.parse(s1, s2, (immutableList0.size() == 1 ? null : ((String)immutableList0.get(1))));
            }
        }
        return s1;
    }

    public String toParsableString() {
        return this.n;
    }

    @Override
    public String toString() {
        return c0.toStringHelper(this).addValue(this.toParsableString()).toString();
    }
}

