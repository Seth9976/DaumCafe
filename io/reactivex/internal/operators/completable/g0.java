package io.reactivex.internal.operators.completable;

import v7.A;
import v7.H;
import v7.g;

public final class g0 extends A {
    public final g b;

    public g0(g g0) {
        super();
        this.b = g0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        f0 f00 = new f0(h0);
        this.b.subscribe(f00);
    }
}

