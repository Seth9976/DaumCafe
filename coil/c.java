package coil;

import coil.decode.j;
import coil.fetch.m;
import coil.fetch.n;
import coil.fetch.v;
import coil.request.p;
import g2.b;
import h2.d;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;

public final class c {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    public c() {
        this(h0.emptyList(), h0.emptyList(), h0.emptyList(), h0.emptyList(), h0.emptyList());
    }

    public c(List list0, List list1, List list2, List list3, List list4) {
        super();
        this.a = list0;
        this.b = list1;
        this.c = list2;
        this.d = list3;
        this.e = list4;
    }

    public c(List list0, List list1, List list2, List list3, List list4, s s0) {
        this(list0, list1, list2, list3, list4);
    }

    public final List getDecoderFactories() {
        return this.e;
    }

    public final List getFetcherFactories() {
        return this.d;
    }

    public final List getInterceptors() {
        return this.a;
    }

    public final List getKeyers() {
        return this.c;
    }

    public final List getMappers() {
        return this.b;
    }

    public final String key(Object object0, p p0) {
        List list0 = this.c;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Pair pair0 = (Pair)list0.get(v1);
            b b0 = (b)pair0.component1();
            if(((Class)pair0.component2()).isAssignableFrom(object0.getClass())) {
                A.checkNotNull(b0, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String s = b0.key(object0, p0);
                if(s != null) {
                    return s;
                }
            }
        }
        return null;
    }

    public final Object map(Object object0, p p0) {
        List list0 = this.b;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Pair pair0 = (Pair)list0.get(v1);
            d d0 = (d)pair0.component1();
            if(((Class)pair0.component2()).isAssignableFrom(object0.getClass())) {
                A.checkNotNull(d0, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object object1 = d0.map(object0, p0);
                if(object1 != null) {
                    object0 = object1;
                }
            }
        }
        return object0;
    }

    public final coil.b newBuilder() {
        return new coil.b(this);
    }

    public final Pair newDecoder(v v0, p p0, i i0) {
        return c.newDecoder$default(this, v0, p0, i0, 0, 8, null);
    }

    public final Pair newDecoder(v v0, p p0, i i0, int v1) {
        List list0 = this.e;
        int v2 = list0.size();
        while(v1 < v2) {
            j j0 = ((coil.decode.i)list0.get(v1)).create(v0, p0, i0);
            if(j0 != null) {
                return t.to(j0, v1);
            }
            ++v1;
        }
        return null;
    }

    public static Pair newDecoder$default(c c0, v v0, p p0, i i0, int v1, int v2, Object object0) {
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        return c0.newDecoder(v0, p0, i0, v1);
    }

    public final Pair newFetcher(Object object0, p p0, i i0) {
        return c.newFetcher$default(this, object0, p0, i0, 0, 8, null);
    }

    public final Pair newFetcher(Object object0, p p0, i i0, int v) {
        List list0 = this.d;
        int v1 = list0.size();
        while(v < v1) {
            Pair pair0 = (Pair)list0.get(v);
            m m0 = (m)pair0.component1();
            if(((Class)pair0.component2()).isAssignableFrom(object0.getClass())) {
                A.checkNotNull(m0, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                n n0 = m0.create(object0, p0, i0);
                if(n0 != null) {
                    return t.to(n0, v);
                }
            }
            ++v;
        }
        return null;
    }

    public static Pair newFetcher$default(c c0, Object object0, p p0, i i0, int v, int v1, Object object1) {
        if((v1 & 8) != 0) {
            v = 0;
        }
        return c0.newFetcher(object0, p0, i0, v);
    }
}

