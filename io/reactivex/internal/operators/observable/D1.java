package io.reactivex.internal.operators.observable;

import oe.b;
import v7.A;
import v7.H;

public final class d1 extends A {
    public final b b;

    public d1(b b0) {
        super();
        this.b = b0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        c1 c10 = new c1(h0);
        this.b.subscribe(c10);
    }
}

