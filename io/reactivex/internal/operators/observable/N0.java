package io.reactivex.internal.operators.observable;

import io.reactivex.observers.g;
import java.util.concurrent.TimeUnit;
import v7.F;
import v7.H;
import v7.L;
import v7.M;

public final class n0 extends a {
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final boolean f;

    public n0(F f0, long v, TimeUnit timeUnit0, M m0, boolean z) {
        super(f0);
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        H h1 = this.f ? h0 : new g(h0);
        L l0 = this.e.createWorker();
        m0 m00 = new m0(h1, this.c, this.d, l0, this.f);
        this.b.subscribe(m00);
    }
}

