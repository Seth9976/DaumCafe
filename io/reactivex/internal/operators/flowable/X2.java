package io.reactivex.internal.operators.flowable;

import A7.c;
import oe.b;
import v7.N;
import v7.Q;

public final class x2 extends N {
    public final b b;
    public final Object c;
    public final c d;

    public x2(b b0, Object object0, c c0) {
        super();
        this.b = b0;
        this.c = object0;
        this.d = c0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        w2 w20 = new w2(q0, this.d, this.c);
        this.b.subscribe(w20);
    }
}

