package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class o1 extends a {
    public o1(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        n1 n10 = new n1(c0);
        this.c.subscribe(n10);
    }
}

