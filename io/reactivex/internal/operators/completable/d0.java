package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import v7.M;
import v7.a;
import v7.d;

public final class d0 extends a {
    public final long b;
    public final TimeUnit c;
    public final M d;

    public d0(long v, TimeUnit timeUnit0, M m0) {
        super();
        this.b = v;
        this.c = timeUnit0;
        this.d = m0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        CompletableTimer.TimerDisposable completableTimer$TimerDisposable0 = new CompletableTimer.TimerDisposable(d0);
        d0.onSubscribe(completableTimer$TimerDisposable0);
        completableTimer$TimerDisposable0.setFuture(this.d.scheduleDirect(completableTimer$TimerDisposable0, this.b, this.c));
    }
}

