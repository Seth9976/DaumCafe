package io.reactivex.internal.operators.observable;

import A7.q;
import v7.F;
import v7.H;

public final class r extends a {
    public final q c;

    public r(F f0, q q0) {
        super(f0);
        this.c = q0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        io.reactivex.internal.operators.observable.q q0 = new io.reactivex.internal.operators.observable.q(h0, this.c);
        this.b.subscribe(q0);
    }
}

