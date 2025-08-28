package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.observers.g;
import v7.F;
import v7.H;

public final class f0 extends a {
    public final o c;

    public f0(F f0, o o0) {
        super(f0);
        this.c = o0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        e0 e00 = new e0(new g(h0), this.c);
        this.b.subscribe(e00);
    }
}

