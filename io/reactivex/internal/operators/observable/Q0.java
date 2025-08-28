package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.SequentialDisposable;
import v7.A;
import v7.F;
import v7.H;

public final class q0 extends A {
    public final F b;
    public final F c;

    public q0(F f0, F f1) {
        super();
        this.b = f0;
        this.c = f1;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        SequentialDisposable sequentialDisposable0 = new SequentialDisposable();
        h0.onSubscribe(sequentialDisposable0);
        p0 p00 = new p0(this, sequentialDisposable0, h0);
        this.c.subscribe(p00);
    }
}

