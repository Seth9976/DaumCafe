package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class c3 extends a {
    public final long c;

    public c3(F f0, long v) {
        super(f0);
        this.c = v;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        b3 b30 = new b3(h0, this.c);
        this.b.subscribe(b30);
    }
}

