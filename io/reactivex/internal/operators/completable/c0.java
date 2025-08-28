package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.M;
import v7.a;
import v7.d;
import v7.g;

public final class c0 extends a {
    public final g b;
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final g f;

    public c0(g g0, long v, TimeUnit timeUnit0, M m0, g g1) {
        super();
        this.b = g0;
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = g1;
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        io.reactivex.disposables.a a0 = new io.reactivex.disposables.a();
        d0.onSubscribe(a0);
        AtomicBoolean atomicBoolean0 = new AtomicBoolean();
        a0 a00 = new a0(this, atomicBoolean0, a0, d0);
        a0.add(this.e.scheduleDirect(a00, this.c, this.d));
        b0 b00 = new b0(a0, atomicBoolean0, d0);
        this.b.subscribe(b00);
    }
}

