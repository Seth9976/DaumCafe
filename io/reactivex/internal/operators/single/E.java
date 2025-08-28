package io.reactivex.internal.operators.single;

import A7.d;
import v7.N;
import v7.Q;
import v7.U;

public final class e extends N {
    public final U b;
    public final Object c;
    public final d d;

    public e(U u0, Object object0, d d0) {
        super();
        this.b = u0;
        this.c = object0;
        this.d = d0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        io.reactivex.internal.operators.single.d d0 = new io.reactivex.internal.operators.single.d(this, q0);
        this.b.subscribe(d0);
    }
}

