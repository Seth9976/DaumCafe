package io.reactivex.internal.operators.single;

import A7.g;
import v7.N;
import v7.Q;
import v7.U;

public final class u extends N {
    public final U b;
    public final g c;

    public u(U u0, g g0) {
        super();
        this.b = u0;
        this.c = g0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        t t0 = new t(q0, this.c);
        this.b.subscribe(t0);
    }
}

