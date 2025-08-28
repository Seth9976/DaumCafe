package io.reactivex.internal.operators.flowable;

import C7.b;
import F7.a;
import v7.N;
import v7.Q;
import v7.j;

public final class f3 extends N implements b {
    public final j b;
    public final Object c;

    public f3(j j0, Object object0) {
        super();
        this.b = j0;
        this.c = object0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return a.onAssembly(new b3(this.b, this.c, true));
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        e3 e30 = new e3(q0, this.c);
        this.b.subscribe(e30);
    }
}

