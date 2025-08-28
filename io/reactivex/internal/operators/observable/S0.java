package io.reactivex.internal.operators.observable;

import A7.o;
import v7.F;
import v7.H;

public final class s0 extends a {
    public final o c;

    public s0(F f0, o o0) {
        super(f0);
        this.c = o0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        r0 r00 = new r0(h0, this.c);
        this.b.subscribe(r00);
    }
}

