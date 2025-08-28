package io.reactivex.internal.operators.observable;

import C7.d;
import v7.A;
import v7.F;
import v7.a;

public final class q1 extends a implements d {
    public final F b;

    public q1(F f0) {
        super();
        this.b = f0;
    }

    @Override  // C7.d
    public A fuseToObservable() {
        return F7.a.onAssembly(new o1(this.b));
    }

    @Override  // v7.a
    public void subscribeActual(v7.d d0) {
        p1 p10 = new p1(d0);
        this.b.subscribe(p10);
    }
}

