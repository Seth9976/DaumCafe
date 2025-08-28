package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class s3 extends a {
    public final long d;

    public s3(j j0, long v) {
        super(j0);
        this.d = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTake.TakeSubscriber flowableTake$TakeSubscriber0 = new FlowableTake.TakeSubscriber(c0, this.d);
        this.c.subscribe(flowableTake$TakeSubscriber0);
    }
}

