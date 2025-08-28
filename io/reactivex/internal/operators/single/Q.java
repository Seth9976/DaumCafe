package io.reactivex.internal.operators.single;

import A7.o;
import v7.N;
import v7.t;

public final class q extends v7.q {
    public final N b;
    public final o c;

    public q(N n0, o o0) {
        super();
        this.b = n0;
        this.c = o0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        p p0 = new p(t0, this.c);
        this.b.subscribe(p0);
    }
}

