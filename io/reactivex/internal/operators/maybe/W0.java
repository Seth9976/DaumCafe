package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.operators.mixed.j;
import v7.N;
import v7.Q;
import v7.q;

public final class w0 extends N {
    public final q b;

    public w0(q q0) {
        super();
        this.b = q0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        j j0 = new j(q0);
        this.b.subscribe(j0);
    }
}

