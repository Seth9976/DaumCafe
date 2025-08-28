package io.reactivex.internal.operators.observable;

import A7.o;
import v7.F;
import v7.H;

public final class e2 extends a {
    public final o c;

    public e2(F f0, o o0) {
        super(f0);
        this.c = o0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        d2 d20 = new d2(h0, this.c);
        this.b.subscribe(d20);
    }
}

