package io.reactivex.internal.operators.observable;

import v7.A;
import v7.F;
import v7.H;

public final class e1 extends A {
    public final F b;

    public e1(F f0) {
        super();
        this.b = f0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.b.subscribe(h0);
    }
}

