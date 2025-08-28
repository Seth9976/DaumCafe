package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class n3 extends a {
    public final F c;

    public n3(F f0, F f1) {
        super(f0);
        this.c = f1;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        m3 m30 = new m3(h0, this.c);
        h0.onSubscribe(m30.d);
        this.b.subscribe(m30);
    }
}

