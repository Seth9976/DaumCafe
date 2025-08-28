package io.reactivex.internal.operators.observable;

import io.reactivex.observers.g;
import java.util.concurrent.TimeUnit;
import v7.F;
import v7.H;
import v7.L;
import v7.M;

public final class h0 extends a {
    public final long c;
    public final TimeUnit d;
    public final M e;

    public h0(F f0, long v, TimeUnit timeUnit0, M m0) {
        super(f0);
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        g g0 = new g(h0);
        L l0 = this.e.createWorker();
        g0 g00 = new g0(g0, this.c, this.d, l0);
        this.b.subscribe(g00);
    }
}

