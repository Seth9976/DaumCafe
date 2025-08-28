package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class q3 extends a {
    public final long c;

    public q3(F f0, long v) {
        super(f0);
        this.c = v;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        p3 p30 = new p3(h0, this.c);
        this.b.subscribe(p30);
    }
}

