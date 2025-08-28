package io.reactivex.internal.operators.flowable;

import A7.c;
import io.reactivex.subscribers.d;
import oe.b;
import v7.j;

public final class l4 extends a {
    public final c d;
    public final b e;

    public l4(j j0, c c0, b b0) {
        super(j0);
        this.d = c0;
        this.e = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        d d0 = new d(c0);
        FlowableWithLatestFrom.WithLatestFromSubscriber flowableWithLatestFrom$WithLatestFromSubscriber0 = new FlowableWithLatestFrom.WithLatestFromSubscriber(d0, this.d);
        d0.onSubscribe(flowableWithLatestFrom$WithLatestFromSubscriber0);
        k4 k40 = new k4(flowableWithLatestFrom$WithLatestFromSubscriber0);
        this.e.subscribe(k40);
        this.c.subscribe(flowableWithLatestFrom$WithLatestFromSubscriber0);
    }
}

