package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class h3 extends a {
    public final long d;

    public h3(j j0, long v) {
        super(j0);
        this.d = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        g3 g30 = new g3(c0, this.d);
        this.c.subscribe(g30);
    }
}

