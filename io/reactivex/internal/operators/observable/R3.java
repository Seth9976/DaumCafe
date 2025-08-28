package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class r3 extends a {
    public final int c;

    public r3(F f0, int v) {
        super(f0);
        this.c = v;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableTakeLast.TakeLastObserver observableTakeLast$TakeLastObserver0 = new ObservableTakeLast.TakeLastObserver(h0, this.c);
        this.b.subscribe(observableTakeLast$TakeLastObserver0);
    }
}

