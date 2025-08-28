package io.reactivex.internal.operators.single;

import oe.b;
import v7.N;
import v7.Q;
import v7.U;

public final class n extends N {
    public final U b;
    public final b c;

    public n(U u0, b b0) {
        super();
        this.b = u0;
        this.c = b0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDelayWithPublisher.OtherSubscriber singleDelayWithPublisher$OtherSubscriber0 = new SingleDelayWithPublisher.OtherSubscriber(q0, this.b);
        this.c.subscribe(singleDelayWithPublisher$OtherSubscriber0);
    }
}

