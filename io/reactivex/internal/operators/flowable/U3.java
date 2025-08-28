package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class u3 extends a {
    public u3(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTakeLastOne.TakeLastOneSubscriber flowableTakeLastOne$TakeLastOneSubscriber0 = new FlowableTakeLastOne.TakeLastOneSubscriber(c0);
        this.c.subscribe(flowableTakeLastOne$TakeLastOneSubscriber0);
    }
}

