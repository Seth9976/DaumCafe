package io.reactivex.internal.operators.observable;

import A7.g;
import D7.a;
import v7.A;
import v7.H;

public final class z2 extends a {
    public final a b;
    public final A c;

    public z2(a a0, A a1) {
        super();
        this.b = a0;
        this.c = a1;
    }

    @Override  // D7.a
    public void connect(g g0) {
        this.b.connect(g0);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.c.subscribe(h0);
    }
}

