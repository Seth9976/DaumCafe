package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import v7.M;
import v7.N;
import v7.Q;
import v7.U;

public final class q0 extends N {
    public final U b;
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final U f;

    public q0(U u0, long v, TimeUnit timeUnit0, M m0, U u1) {
        super();
        this.b = u0;
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = u1;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleTimeout.TimeoutMainObserver singleTimeout$TimeoutMainObserver0 = new SingleTimeout.TimeoutMainObserver(q0, this.f, this.c, this.d);
        q0.onSubscribe(singleTimeout$TimeoutMainObserver0);
        b b0 = this.e.scheduleDirect(singleTimeout$TimeoutMainObserver0, this.c, this.d);
        DisposableHelper.replace(singleTimeout$TimeoutMainObserver0.task, b0);
        this.b.subscribe(singleTimeout$TimeoutMainObserver0);
    }
}

