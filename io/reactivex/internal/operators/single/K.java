package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import v7.M;
import v7.N;
import v7.Q;
import v7.U;

public final class k extends N {
    public final U b;
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final boolean f;

    public k(U u0, long v, TimeUnit timeUnit0, M m0, boolean z) {
        super();
        this.b = u0;
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = z;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        q0.onSubscribe(sequentialDisposable0);
        j j0 = new j(this, sequentialDisposable0, q0);
        this.b.subscribe(j0);
    }
}

