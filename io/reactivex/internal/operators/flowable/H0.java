package io.reactivex.internal.operators.flowable;

import io.reactivex.subscribers.d;
import java.util.concurrent.TimeUnit;
import oe.c;
import v7.L;
import v7.M;
import v7.j;

public final class h0 extends a {
    public final long d;
    public final TimeUnit e;
    public final M f;

    public h0(j j0, long v, TimeUnit timeUnit0, M m0) {
        super(j0);
        this.d = v;
        this.e = timeUnit0;
        this.f = m0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        d d0 = new d(c0);
        L l0 = this.f.createWorker();
        FlowableDebounceTimed.DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber0 = new FlowableDebounceTimed.DebounceTimedSubscriber(d0, this.d, this.e, l0);
        this.c.subscribe(flowableDebounceTimed$DebounceTimedSubscriber0);
    }
}

