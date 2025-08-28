package io.reactivex.internal.operators.single;

import A7.o;
import v7.N;
import v7.Q;
import v7.U;

public final class h0 extends N {
    public final U b;
    public final o c;

    public h0(U u0, o o0) {
        super();
        this.b = u0;
        this.c = o0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        g0 g00 = new g0(q0, this.c);
        this.b.subscribe(g00);
    }
}

