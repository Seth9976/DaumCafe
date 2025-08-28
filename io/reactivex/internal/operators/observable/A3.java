package io.reactivex.internal.operators.observable;

import v7.F;
import v7.N;
import v7.Q;

public final class a3 extends N {
    public final F b;
    public final Object c;

    public a3(F f0, Object object0) {
        super();
        this.b = f0;
        this.c = object0;
    }

    @Override  // v7.N
    public void subscribeActual(Q q0) {
        Z2 z20 = new Z2(q0, this.c);
        this.b.subscribe(z20);
    }
}

