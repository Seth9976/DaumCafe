package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;
import oe.c;
import v7.M;
import v7.j;

public final class j3 extends a {
    public final long d;
    public final TimeUnit e;
    public final M f;
    public final int g;
    public final boolean h;

    public j3(j j0, long v, TimeUnit timeUnit0, M m0, int v1, boolean z) {
        super(j0);
        this.d = v;
        this.e = timeUnit0;
        this.f = m0;
        this.g = v1;
        this.h = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSkipLastTimed.SkipLastTimedSubscriber flowableSkipLastTimed$SkipLastTimedSubscriber0 = new FlowableSkipLastTimed.SkipLastTimedSubscriber(c0, this.d, this.e, this.f, this.g, this.h);
        this.c.subscribe(flowableSkipLastTimed$SkipLastTimedSubscriber0);
    }
}

