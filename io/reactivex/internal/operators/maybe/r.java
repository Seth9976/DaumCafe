package io.reactivex.internal.operators.maybe;

import oe.b;
import v7.t;
import v7.w;

public final class r extends a {
    public final b c;

    public r(w w0, b b0) {
        super(w0);
        this.c = b0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        q q0 = new q(t0, this.b);
        this.c.subscribe(q0);
    }
}

