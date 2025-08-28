package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class g2 extends a {
    public g2(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnBackpressureError.BackpressureErrorSubscriber flowableOnBackpressureError$BackpressureErrorSubscriber0 = new FlowableOnBackpressureError.BackpressureErrorSubscriber(c0);
        this.c.subscribe(flowableOnBackpressureError$BackpressureErrorSubscriber0);
    }
}

