package io.reactivex.internal.operators.single;

import io.reactivex.internal.operators.mixed.j;
import v7.N;
import v7.Q;

public final class i0 extends N {
    public final N b;

    public i0(N n0) {
        super();
        this.b = n0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        j j0 = new j(q0);
        this.b.subscribe(j0);
    }
}

