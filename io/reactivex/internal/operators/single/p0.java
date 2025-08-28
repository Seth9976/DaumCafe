package io.reactivex.internal.operators.single;

import oe.b;
import v7.N;
import v7.Q;
import v7.U;

public final class p0 extends N {
    public final U b;
    public final b c;

    public p0(U u0, b b0) {
        super();
        this.b = u0;
        this.c = b0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleTakeUntil.TakeUntilMainObserver singleTakeUntil$TakeUntilMainObserver0 = new SingleTakeUntil.TakeUntilMainObserver(q0);
        q0.onSubscribe(singleTakeUntil$TakeUntilMainObserver0);
        this.c.subscribe(singleTakeUntil$TakeUntilMainObserver0.other);
        this.b.subscribe(singleTakeUntil$TakeUntilMainObserver0);
    }
}

