package io.reactivex.internal.operators.observable;

import A7.o;
import v7.F;
import v7.H;

public final class c2 extends a {
    public final o c;
    public final boolean d;

    public c2(F f0, o o0, boolean z) {
        super(f0);
        this.c = o0;
        this.d = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        b2 b20 = new b2(h0, this.c, this.d);
        h0.onSubscribe(b20.e);
        this.b.subscribe(b20);
    }
}

