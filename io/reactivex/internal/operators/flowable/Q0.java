package io.reactivex.internal.operators.flowable;

import A7.o;
import oe.c;
import v7.j;

public final class q0 extends a {
    public final o d;

    public q0(j j0, o o0) {
        super(j0);
        this.d = o0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        p0 p00 = new p0(c0, this.d);
        this.c.subscribe(p00);
    }
}

