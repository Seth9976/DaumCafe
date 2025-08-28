package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class t3 extends a {
    public final int d;

    public t3(j j0, int v) {
        super(j0);
        this.d = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTakeLast.TakeLastSubscriber flowableTakeLast$TakeLastSubscriber0 = new FlowableTakeLast.TakeLastSubscriber(c0, this.d);
        this.c.subscribe(flowableTakeLast$TakeLastSubscriber0);
    }
}

