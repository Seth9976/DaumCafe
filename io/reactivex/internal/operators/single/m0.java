package io.reactivex.internal.operators.single;

import A7.o;
import v7.N;
import v7.Q;
import v7.U;

public final class m0 extends N {
    public final U b;
    public final o c;
    public final Object d;

    public m0(U u0, o o0, Object object0) {
        super();
        this.b = u0;
        this.c = o0;
        this.d = object0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        l0 l00 = new l0(this, q0);
        this.b.subscribe(l00);
    }
}

