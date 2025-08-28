package io.reactivex.internal.operators.flowable;

import C7.b;
import F7.a;
import v7.N;
import v7.Q;
import v7.j;

public final class c0 extends N implements b {
    public final j b;

    public c0(j j0) {
        super();
        this.b = j0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return a.onAssembly(new a0(this.b));
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        b0 b00 = new b0(q0);
        this.b.subscribe(b00);
    }
}

