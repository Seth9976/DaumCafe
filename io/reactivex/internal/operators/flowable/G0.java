package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.subscribers.d;
import oe.c;
import v7.j;

public final class g0 extends a {
    public final o d;

    public g0(j j0, o o0) {
        super(j0);
        this.d = o0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableDebounce.DebounceSubscriber flowableDebounce$DebounceSubscriber0 = new FlowableDebounce.DebounceSubscriber(new d(c0), this.d);
        this.c.subscribe(flowableDebounce$DebounceSubscriber0);
    }
}

