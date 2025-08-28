package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class a0 extends a {
    public a0(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableCount.CountSubscriber flowableCount$CountSubscriber0 = new FlowableCount.CountSubscriber(c0);
        this.c.subscribe(flowableCount$CountSubscriber0);
    }
}

