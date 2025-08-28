package io.reactivex.internal.operators.observable;

import A7.q;
import C7.d;
import F7.a;
import v7.A;
import v7.F;
import v7.N;
import v7.Q;

public final class t extends N implements d {
    public final F b;
    public final q c;

    public t(F f0, q q0) {
        super();
        this.b = f0;
        this.c = q0;
    }

    @Override  // C7.d
    public A fuseToObservable() {
        return a.onAssembly(new r(this.b, this.c));
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        s s0 = new s(q0, this.c);
        this.b.subscribe(s0);
    }
}

