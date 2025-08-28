package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class k3 extends a {
    public final b d;

    public k3(j j0, b b0) {
        super(j0);
        this.d = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSkipUntil.SkipUntilMainSubscriber flowableSkipUntil$SkipUntilMainSubscriber0 = new FlowableSkipUntil.SkipUntilMainSubscriber(c0);
        c0.onSubscribe(flowableSkipUntil$SkipUntilMainSubscriber0);
        this.d.subscribe(flowableSkipUntil$SkipUntilMainSubscriber0.other);
        this.c.subscribe(flowableSkipUntil$SkipUntilMainSubscriber0);
    }
}

