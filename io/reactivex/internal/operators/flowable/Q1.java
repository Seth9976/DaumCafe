package io.reactivex.internal.operators.flowable;

import C7.b;
import v7.a;
import v7.d;
import v7.j;

public final class q1 extends a implements b {
    public final j b;

    public q1(j j0) {
        super();
        this.b = j0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return F7.a.onAssembly(new o1(this.b));
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        p1 p10 = new p1(d0);
        this.b.subscribe(p10);
    }
}

