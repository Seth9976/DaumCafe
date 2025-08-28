package io.reactivex.internal.operators.observable;

import A7.d;
import A7.o;
import v7.F;
import v7.H;

public final class y0 extends a {
    public final o c;
    public final d d;

    public y0(F f0, o o0, d d0) {
        super(f0);
        this.c = o0;
        this.d = d0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        x0 x00 = new x0(h0, this.c, this.d);
        this.b.subscribe(x00);
    }
}

