package io.reactivex.internal.operators.observable;

import C7.d;
import F7.a;
import v7.A;
import v7.F;
import v7.N;
import v7.Q;

public final class b0 extends N implements d {
    public final F b;

    public b0(F f0) {
        super();
        this.b = f0;
    }

    @Override  // C7.d
    public A fuseToObservable() {
        return a.onAssembly(new Z(this.b));
    }

    @Override  // v7.N
    public void subscribeActual(Q q0) {
        a0 a00 = new a0(q0);
        this.b.subscribe(a00);
    }
}

