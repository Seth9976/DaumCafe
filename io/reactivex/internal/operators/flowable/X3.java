package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class x3 extends a {
    public final b d;

    public x3(j j0, b b0) {
        super(j0);
        this.d = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTakeUntil.TakeUntilMainSubscriber flowableTakeUntil$TakeUntilMainSubscriber0 = new FlowableTakeUntil.TakeUntilMainSubscriber(c0);
        c0.onSubscribe(flowableTakeUntil$TakeUntilMainSubscriber0);
        this.d.subscribe(flowableTakeUntil$TakeUntilMainSubscriber0.other);
        this.c.subscribe(flowableTakeUntil$TakeUntilMainSubscriber0);
    }
}

