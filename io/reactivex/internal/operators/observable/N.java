package io.reactivex.internal.operators.observable;

import A7.q;
import C7.d;
import F7.a;
import v7.A;
import v7.F;
import v7.N;
import v7.Q;

public final class n extends N implements d {
    public final F b;
    public final q c;

    public n(F f0, q q0) {
        super();
        this.b = f0;
        this.c = q0;
    }

    @Override  // C7.d
    public A fuseToObservable() {
        return a.onAssembly(new l(this.b, this.c));
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        m m0 = new m(q0, this.c);
        this.b.subscribe(m0);
    }
}

