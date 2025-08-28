package io.reactivex.internal.operators.flowable;

import A7.o;
import oe.c;
import v7.j;

public final class j2 extends a {
    public final o d;

    public j2(j j0, o o0) {
        super(j0);
        this.d = o0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnErrorReturn.OnErrorReturnSubscriber flowableOnErrorReturn$OnErrorReturnSubscriber0 = new FlowableOnErrorReturn.OnErrorReturnSubscriber(c0, this.d);
        this.c.subscribe(flowableOnErrorReturn$OnErrorReturnSubscriber0);
    }
}

