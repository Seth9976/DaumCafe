package io.reactivex.internal.operators.completable;

import v7.M;
import v7.a;
import v7.d;
import v7.g;

public final class o extends a {
    public final g b;
    public final M c;

    public o(g g0, M m0) {
        super();
        this.b = g0;
        this.c = m0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        n n0 = new n(d0, this.c);
        this.b.subscribe(n0);
    }
}

