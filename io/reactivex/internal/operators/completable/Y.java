package io.reactivex.internal.operators.completable;

import v7.F;
import v7.a;
import v7.d;

public final class y extends a {
    public final F b;

    public y(F f0) {
        super();
        this.b = f0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        x x0 = new x(d0);
        this.b.subscribe(x0);
    }
}

