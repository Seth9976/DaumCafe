package io.reactivex.internal.operators.observable;

import A7.c;
import io.reactivex.observers.g;
import v7.F;
import v7.H;

public final class k4 extends a {
    public final c c;
    public final F d;

    public k4(F f0, c c0, F f1) {
        super(f0);
        this.c = c0;
        this.d = f1;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        g g0 = new g(h0);
        ObservableWithLatestFrom.WithLatestFromObserver observableWithLatestFrom$WithLatestFromObserver0 = new ObservableWithLatestFrom.WithLatestFromObserver(g0, this.c);
        g0.onSubscribe(observableWithLatestFrom$WithLatestFromObserver0);
        j4 j40 = new j4(observableWithLatestFrom$WithLatestFromObserver0);
        this.d.subscribe(j40);
        this.b.subscribe(observableWithLatestFrom$WithLatestFromObserver0);
    }
}

