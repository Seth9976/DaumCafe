package io.reactivex.internal.operators.flowable;

import A7.g;
import oe.c;
import v7.j;

public final class f2 extends a implements g {
    public final g d;

    public f2(j j0) {
        super(j0);
        this.d = this;
    }

    public f2(j j0, g g0) {
        super(j0);
        this.d = g0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableOnBackpressureDrop.BackpressureDropSubscriber flowableOnBackpressureDrop$BackpressureDropSubscriber0 = new FlowableOnBackpressureDrop.BackpressureDropSubscriber(c0, this.d);
        this.c.subscribe(flowableOnBackpressureDrop$BackpressureDropSubscriber0);
    }
}

