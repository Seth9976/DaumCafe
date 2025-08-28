package io.reactivex.internal.operators.completable;

import io.reactivex.internal.observers.m;
import oe.c;
import v7.g;
import v7.j;

public final class e0 extends j {
    public final g c;

    public e0(g g0) {
        super();
        this.c = g0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        m m0 = new m(c0);
        this.c.subscribe(m0);
    }
}

