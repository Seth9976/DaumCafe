package io.reactivex.internal.operators.observable;

import A7.c;
import v7.F;
import v7.q;
import v7.t;

public final class p2 extends q {
    public final F b;
    public final c c;

    public p2(F f0, c c0) {
        super();
        this.b = f0;
        this.c = c0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        o2 o20 = new o2(t0, this.c);
        this.b.subscribe(o20);
    }
}

