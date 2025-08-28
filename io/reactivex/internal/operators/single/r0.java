package io.reactivex.internal.operators.single;

import java.util.concurrent.TimeUnit;
import v7.M;
import v7.N;
import v7.Q;

public final class r0 extends N {
    public final long b;
    public final TimeUnit c;
    public final M d;

    public r0(long v, TimeUnit timeUnit0, M m0) {
        super();
        this.b = v;
        this.c = timeUnit0;
        this.d = m0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleTimer.TimerDisposable singleTimer$TimerDisposable0 = new SingleTimer.TimerDisposable(q0);
        q0.onSubscribe(singleTimer$TimerDisposable0);
        singleTimer$TimerDisposable0.setFuture(this.d.scheduleDirect(singleTimer$TimerDisposable0, this.b, this.c));
    }
}

