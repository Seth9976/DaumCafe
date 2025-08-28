package io.reactivex.internal.operators.flowable;

import C7.b;
import F7.a;
import v7.j;
import v7.q;
import v7.t;

public final class d3 extends q implements b {
    public final j b;

    public d3(j j0) {
        super();
        this.b = j0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return a.onAssembly(new b3(this.b, null, false));
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        c3 c30 = new c3(t0);
        this.b.subscribe(c30);
    }
}

