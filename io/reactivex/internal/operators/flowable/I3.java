package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class i3 extends a {
    public final int d;

    public i3(j j0, int v) {
        super(j0);
        this.d = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSkipLast.SkipLastSubscriber flowableSkipLast$SkipLastSubscriber0 = new FlowableSkipLast.SkipLastSubscriber(c0, this.d);
        this.c.subscribe(flowableSkipLast$SkipLastSubscriber0);
    }
}

