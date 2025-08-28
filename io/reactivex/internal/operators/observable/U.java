package io.reactivex.internal.operators.observable;

import A7.g;
import D7.a;
import java.util.concurrent.atomic.AtomicInteger;
import v7.A;
import v7.H;

public final class u extends A {
    public final a b;
    public final int c;
    public final g d;
    public final AtomicInteger e;

    public u(a a0, int v, g g0) {
        super();
        this.b = a0;
        this.c = v;
        this.d = g0;
        this.e = new AtomicInteger();
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        a a0 = this.b;
        a0.subscribe(h0);
        if(this.e.incrementAndGet() == this.c) {
            a0.connect(this.d);
        }
    }
}

