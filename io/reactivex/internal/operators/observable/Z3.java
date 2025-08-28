package io.reactivex.internal.operators.observable;

import A7.q;
import v7.F;
import v7.H;

public final class z3 extends a {
    public final q c;

    public z3(F f0, q q0) {
        super(f0);
        this.c = q0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        y3 y30 = new y3(h0, this.c);
        this.b.subscribe(y30);
    }
}

