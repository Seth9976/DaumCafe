package io.reactivex.internal.operators.flowable;

import io.reactivex.subscribers.d;
import java.util.concurrent.TimeUnit;
import oe.c;
import v7.L;
import v7.M;
import v7.j;

public final class n0 extends a {
    public final long d;
    public final TimeUnit e;
    public final M f;
    public final boolean g;

    public n0(j j0, long v, TimeUnit timeUnit0, M m0, boolean z) {
        super(j0);
        this.d = v;
        this.e = timeUnit0;
        this.f = m0;
        this.g = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        c c1 = this.g ? c0 : new d(c0);
        L l0 = this.f.createWorker();
        m0 m00 = new m0(c1, this.d, this.e, l0, this.g);
        this.c.subscribe(m00);
    }
}

