package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.A;
import v7.j;

public final class d1 extends j {
    public final A c;

    public d1(A a0) {
        super();
        this.c = a0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        c1 c10 = new c1(c0);
        this.c.subscribe(c10);
    }
}

