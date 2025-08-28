package io.reactivex.internal.operators.maybe;

import C7.i;
import v7.U;
import v7.q;
import v7.t;

public final class h0 extends q implements i {
    public final U b;

    public h0(U u0) {
        super();
        this.b = u0;
    }

    @Override  // C7.i
    public U source() {
        return this.b;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        g0 g00 = new g0(t0);
        this.b.subscribe(g00);
    }
}

