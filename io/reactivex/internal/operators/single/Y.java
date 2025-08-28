package io.reactivex.internal.operators.single;

import A7.a;
import v7.N;
import v7.Q;
import v7.U;

public final class y extends N {
    public final U b;
    public final a c;

    public y(U u0, a a0) {
        super();
        this.b = u0;
        this.c = a0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDoOnDispose.DoOnDisposeObserver singleDoOnDispose$DoOnDisposeObserver0 = new SingleDoOnDispose.DoOnDisposeObserver(q0, this.c);
        this.b.subscribe(singleDoOnDispose$DoOnDisposeObserver0);
    }
}

