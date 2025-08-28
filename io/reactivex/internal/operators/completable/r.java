package io.reactivex.internal.operators.completable;

import v7.a;
import v7.d;
import v7.g;

public final class r extends a {
    public final g b;
    public final A7.g c;

    public r(g g0, A7.g g1) {
        super();
        this.b = g0;
        this.c = g1;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        q q0 = new q(this, d0);
        this.b.subscribe(q0);
    }
}

