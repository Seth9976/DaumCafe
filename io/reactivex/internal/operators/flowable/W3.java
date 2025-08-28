package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class w3 extends j {
    public final b c;
    public final long d;

    public w3(b b0, long v) {
        super();
        this.c = b0;
        this.d = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTake.TakeSubscriber flowableTake$TakeSubscriber0 = new FlowableTake.TakeSubscriber(c0, this.d);
        this.c.subscribe(flowableTake$TakeSubscriber0);
    }
}

