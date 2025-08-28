package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class o1 extends a {
    public o1(F f0) {
        super(f0);
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        n1 n10 = new n1(h0);
        this.b.subscribe(n10);
    }
}

