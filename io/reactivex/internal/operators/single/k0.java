package io.reactivex.internal.operators.single;

import v7.M;
import v7.N;
import v7.Q;
import v7.U;

public final class k0 extends N {
    public final U b;
    public final M c;

    public k0(U u0, M m0) {
        super();
        this.b = u0;
        this.c = m0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleObserveOn.ObserveOnSingleObserver singleObserveOn$ObserveOnSingleObserver0 = new SingleObserveOn.ObserveOnSingleObserver(q0, this.c);
        this.b.subscribe(singleObserveOn$ObserveOnSingleObserver0);
    }
}

