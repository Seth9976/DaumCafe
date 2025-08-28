package io.reactivex.internal.operators.flowable;

import A7.o;
import oe.c;
import v7.j;

public final class i2 extends a {
    public final o d;
    public final boolean e;

    public i2(j j0, o o0, boolean z) {
        super(j0);
        this.d = o0;
        this.e = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnErrorNext.OnErrorNextSubscriber flowableOnErrorNext$OnErrorNextSubscriber0 = new FlowableOnErrorNext.OnErrorNextSubscriber(c0, this.d, this.e);
        c0.onSubscribe(flowableOnErrorNext$OnErrorNextSubscriber0);
        this.c.subscribe(flowableOnErrorNext$OnErrorNextSubscriber0);
    }
}

