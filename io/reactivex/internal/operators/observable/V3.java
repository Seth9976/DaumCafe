package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class v3 extends a {
    public final F c;

    public v3(F f0, F f1) {
        super(f0);
        this.c = f1;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableTakeUntil.TakeUntilMainObserver observableTakeUntil$TakeUntilMainObserver0 = new ObservableTakeUntil.TakeUntilMainObserver(h0);
        h0.onSubscribe(observableTakeUntil$TakeUntilMainObserver0);
        this.c.subscribe(observableTakeUntil$TakeUntilMainObserver0.otherObserver);
        this.b.subscribe(observableTakeUntil$TakeUntilMainObserver0);
    }
}

