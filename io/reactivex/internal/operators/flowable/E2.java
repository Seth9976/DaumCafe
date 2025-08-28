package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import oe.c;
import v7.j;

public final class e2 extends a {
    public final long d;
    public final A7.a e;
    public final BackpressureOverflowStrategy f;

    public e2(j j0, long v, A7.a a0, BackpressureOverflowStrategy backpressureOverflowStrategy0) {
        super(j0);
        this.d = v;
        this.e = a0;
        this.f = backpressureOverflowStrategy0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnBackpressureBufferStrategy.OnBackpressureBufferStrategySubscriber flowableOnBackpressureBufferStrategy$OnBackpressureBufferStrategySubscriber0 = new FlowableOnBackpressureBufferStrategy.OnBackpressureBufferStrategySubscriber(c0, this.e, this.f, this.d);
        this.c.subscribe(flowableOnBackpressureBufferStrategy$OnBackpressureBufferStrategySubscriber0);
    }
}

