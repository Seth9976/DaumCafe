package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import oe.c;
import v7.M;
import v7.j;

public final class v3 extends a {
    public final long d;
    public final long e;
    public final TimeUnit f;
    public final M g;
    public final int h;
    public final boolean i;

    public v3(j j0, long v, long v1, TimeUnit timeUnit0, M m0, int v2, boolean z) {
        super(j0);
        this.d = v;
        this.e = v1;
        this.f = timeUnit0;
        this.g = m0;
        this.h = v2;
        this.i = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableTakeLastTimed.TakeLastTimedSubscriber flowableTakeLastTimed$TakeLastTimedSubscriber0 = new FlowableTakeLastTimed.TakeLastTimedSubscriber(c0, this.d, this.e, this.f, this.g, this.h, this.i);
        this.c.subscribe(flowableTakeLastTimed$TakeLastTimedSubscriber0);
    }
}

