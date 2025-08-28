package io.reactivex.internal.operators.single;

import v7.N;
import v7.Q;
import v7.U;
import v7.g;

public final class l extends N {
    public final U b;
    public final g c;

    public l(U u0, g g0) {
        super();
        this.b = u0;
        this.c = g0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDelayWithCompletable.OtherObserver singleDelayWithCompletable$OtherObserver0 = new SingleDelayWithCompletable.OtherObserver(q0, this.b);
        this.c.subscribe(singleDelayWithCompletable$OtherObserver0);
    }
}

