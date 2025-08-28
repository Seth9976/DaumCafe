package io.reactivex.internal.operators.flowable;

import A7.q;
import oe.c;
import v7.j;

public final class p extends a {
    public final q d;

    public p(j j0, q q0) {
        super(j0);
        this.d = q0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableAny.AnySubscriber flowableAny$AnySubscriber0 = new FlowableAny.AnySubscriber(c0, this.d);
        this.c.subscribe(flowableAny$AnySubscriber0);
    }
}

