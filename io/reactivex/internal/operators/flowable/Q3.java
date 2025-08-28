package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class q3 extends a {
    public final b d;

    public q3(j j0, b b0) {
        super(j0);
        this.d = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        p3 p30 = new p3(c0, this.d);
        c0.onSubscribe(p30.d);
        this.c.subscribe(p30);
    }
}

