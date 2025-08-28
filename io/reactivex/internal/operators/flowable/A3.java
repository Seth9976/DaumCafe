package io.reactivex.internal.operators.flowable;

import io.reactivex.subscribers.d;
import oe.c;
import v7.j;

public final class a3 extends a {
    public a3(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        d d0 = new d(c0);
        this.c.subscribe(d0);
    }
}

