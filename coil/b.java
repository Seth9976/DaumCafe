package coil;

import coil.decode.i;
import coil.fetch.m;
import coil.intercept.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

public final class b {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;

    public b() {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public b(c c0) {
        super();
        this.a = s0.toMutableList(c0.getInterceptors());
        this.b = s0.toMutableList(c0.getMappers());
        this.c = s0.toMutableList(c0.getKeyers());
        this.d = s0.toMutableList(c0.getFetcherFactories());
        this.e = s0.toMutableList(c0.getDecoderFactories());
    }

    public final b add(i i0) {
        this.e.add(i0);
        return this;
    }

    public final b add(m m0) {
        A.reifiedOperationMarker(4, "T");
        return this.add(m0, Object.class);
    }

    public final b add(m m0, Class class0) {
        Pair pair0 = t.to(m0, class0);
        this.d.add(pair0);
        return this;
    }

    public final b add(d d0) {
        this.a.add(d0);
        return this;
    }

    public final b add(g2.b b0) {
        A.reifiedOperationMarker(4, "T");
        return this.add(b0, Object.class);
    }

    public final b add(g2.b b0, Class class0) {
        Pair pair0 = t.to(b0, class0);
        this.c.add(pair0);
        return this;
    }

    public final b add(h2.d d0) {
        A.reifiedOperationMarker(4, "T");
        return this.add(d0, Object.class);
    }

    public final b add(h2.d d0, Class class0) {
        Pair pair0 = t.to(d0, class0);
        this.b.add(pair0);
        return this;
    }

    public final c build() {
        return new c(coil.util.c.toImmutableList(this.a), coil.util.c.toImmutableList(this.b), coil.util.c.toImmutableList(this.c), coil.util.c.toImmutableList(this.d), coil.util.c.toImmutableList(this.e), null);
    }

    public final List getDecoderFactories$coil_base_release() {
        return this.e;
    }

    public final List getFetcherFactories$coil_base_release() {
        return this.d;
    }

    public final List getInterceptors$coil_base_release() {
        return this.a;
    }

    public final List getKeyers$coil_base_release() {
        return this.c;
    }

    public final List getMappers$coil_base_release() {
        return this.b;
    }
}

