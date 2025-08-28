package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class b3 extends a {
    public final Object d;
    public final boolean e;

    public b3(j j0, Object object0, boolean z) {
        super(j0);
        this.d = object0;
        this.e = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSingle.SingleElementSubscriber flowableSingle$SingleElementSubscriber0 = new FlowableSingle.SingleElementSubscriber(c0, this.d, this.e);
        this.c.subscribe(flowableSingle$SingleElementSubscriber0);
    }
}

