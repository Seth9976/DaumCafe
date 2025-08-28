package io.reactivex.internal.operators.single;

import v7.A;
import v7.H;
import v7.Q;
import v7.U;

public final class t0 extends A {
    public final U b;

    public t0(U u0) {
        super();
        this.b = u0;
    }

    public static Q create(H h0) {
        return new SingleToObservable.SingleToObservableObserver(h0);
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        Q q0 = t0.create(h0);
        this.b.subscribe(q0);
    }
}

