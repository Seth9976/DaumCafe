package io.reactivex.internal.operators.flowable;

import A7.c;
import v7.j;

public final class t2 extends a {
    public final c d;

    public t2(j j0, c c0) {
        super(j0);
        this.d = c0;
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        FlowableReduce.ReduceSubscriber flowableReduce$ReduceSubscriber0 = new FlowableReduce.ReduceSubscriber(c0, this.d);
        this.c.subscribe(flowableReduce$ReduceSubscriber0);
    }
}

