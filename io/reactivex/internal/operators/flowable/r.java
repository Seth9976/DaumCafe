package io.reactivex.internal.operators.flowable;

import A7.q;
import C7.b;
import F7.a;
import v7.N;
import v7.Q;
import v7.j;

public final class r extends N implements b {
    public final j b;
    public final q c;

    public r(j j0, q q0) {
        super();
        this.b = j0;
        this.c = q0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return a.onAssembly(new p(this.b, this.c));
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        io.reactivex.internal.operators.flowable.q q1 = new io.reactivex.internal.operators.flowable.q(q0, this.c);
        this.b.subscribe(q1);
    }
}

