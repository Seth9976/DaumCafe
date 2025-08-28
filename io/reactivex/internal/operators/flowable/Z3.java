package io.reactivex.internal.operators.flowable;

import A7.q;
import oe.c;
import v7.j;

public final class z3 extends a {
    public final q d;

    public z3(j j0, q q0) {
        super(j0);
        this.d = q0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        y3 y30 = new y3(c0, this.d);
        this.c.subscribe(y30);
    }
}

