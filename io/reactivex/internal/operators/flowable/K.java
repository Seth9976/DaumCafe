package io.reactivex.internal.operators.flowable;

import A7.q;
import oe.c;
import v7.j;

public final class k extends a {
    public final q d;

    public k(j j0, q q0) {
        super(j0);
        this.d = q0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableAll.AllSubscriber flowableAll$AllSubscriber0 = new FlowableAll.AllSubscriber(c0, this.d);
        this.c.subscribe(flowableAll$AllSubscriber0);
    }
}

