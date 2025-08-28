package io.reactivex.internal.operators.maybe;

import C7.e;
import v7.g;
import v7.q;
import v7.t;

public final class d0 extends q implements e {
    public final g b;

    public d0(g g0) {
        super();
        this.b = g0;
    }

    @Override  // C7.e
    public g source() {
        return this.b;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        c0 c00 = new c0(t0);
        this.b.subscribe(c00);
    }
}

