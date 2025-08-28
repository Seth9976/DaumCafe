package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class d3 extends a {
    public final int c;

    public d3(F f0, int v) {
        super(f0);
        this.c = v;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableSkipLast.SkipLastObserver observableSkipLast$SkipLastObserver0 = new ObservableSkipLast.SkipLastObserver(h0, this.c);
        this.b.subscribe(observableSkipLast$SkipLastObserver0);
    }
}

