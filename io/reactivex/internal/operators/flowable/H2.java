package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class h2 extends a {
    public h2(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnBackpressureLatest.BackpressureLatestSubscriber flowableOnBackpressureLatest$BackpressureLatestSubscriber0 = new FlowableOnBackpressureLatest.BackpressureLatestSubscriber(c0);
        this.c.subscribe(flowableOnBackpressureLatest$BackpressureLatestSubscriber0);
    }
}

