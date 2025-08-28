package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class c2 extends a {
    public final int d;
    public final boolean e;
    public final boolean f;
    public final A7.a g;

    public c2(j j0, int v, boolean z, boolean z1, A7.a a0) {
        super(j0);
        this.d = v;
        this.e = z;
        this.f = z1;
        this.g = a0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnBackpressureBuffer.BackpressureBufferSubscriber flowableOnBackpressureBuffer$BackpressureBufferSubscriber0 = new FlowableOnBackpressureBuffer.BackpressureBufferSubscriber(c0, this.d, this.e, this.f, this.g);
        this.c.subscribe(flowableOnBackpressureBuffer$BackpressureBufferSubscriber0);
    }
}

