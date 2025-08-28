package io.reactivex.internal.operators.single;

import v7.N;
import v7.Q;
import v7.U;

public final class a0 extends N {
    public final U b;

    public a0(U u0) {
        super();
        this.b = u0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        Z z0 = new Z(q0);
        this.b.subscribe(z0);
    }
}

