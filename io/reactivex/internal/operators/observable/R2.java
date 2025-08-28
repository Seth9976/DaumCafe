package io.reactivex.internal.operators.observable;

import A7.c;
import v7.F;
import v7.N;
import v7.Q;

public final class r2 extends N {
    public final F b;
    public final Object c;
    public final c d;

    public r2(F f0, Object object0, c c0) {
        super();
        this.b = f0;
        this.c = object0;
        this.d = c0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        q2 q20 = new q2(q0, this.d, this.c);
        this.b.subscribe(q20);
    }
}

