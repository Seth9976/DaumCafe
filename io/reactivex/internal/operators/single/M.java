package io.reactivex.internal.operators.single;

import v7.F;
import v7.N;
import v7.Q;
import v7.U;

public final class m extends N {
    public final U b;
    public final F c;

    public m(U u0, F f0) {
        super();
        this.b = u0;
        this.c = f0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDelayWithObservable.OtherSubscriber singleDelayWithObservable$OtherSubscriber0 = new SingleDelayWithObservable.OtherSubscriber(q0, this.b);
        this.c.subscribe(singleDelayWithObservable$OtherSubscriber0);
    }
}

