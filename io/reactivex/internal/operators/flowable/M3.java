package io.reactivex.internal.operators.flowable;

import A7.q;
import oe.c;
import v7.j;

public final class m3 extends a {
    public final q d;

    public m3(j j0, q q0) {
        super(j0);
        this.d = q0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        l3 l30 = new l3(c0, this.d);
        this.c.subscribe(l30);
    }
}

