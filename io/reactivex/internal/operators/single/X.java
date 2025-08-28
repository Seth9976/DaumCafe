package io.reactivex.internal.operators.single;

import A7.a;
import v7.N;
import v7.Q;
import v7.U;

public final class x extends N {
    public final U b;
    public final a c;

    public x(U u0, a a0) {
        super();
        this.b = u0;
        this.c = a0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDoFinally.DoFinallyObserver singleDoFinally$DoFinallyObserver0 = new SingleDoFinally.DoFinallyObserver(q0, this.c);
        this.b.subscribe(singleDoFinally$DoFinallyObserver0);
    }
}

