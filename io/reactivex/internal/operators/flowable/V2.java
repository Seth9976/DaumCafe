package io.reactivex.internal.operators.flowable;

import A7.c;
import C7.b;
import C7.h;
import F7.a;
import v7.j;
import v7.q;
import v7.t;

public final class v2 extends q implements b, h {
    public final j b;
    public final c c;

    public v2(j j0, c c0) {
        super();
        this.b = j0;
        this.c = c0;
    }

    @Override  // C7.b
    public j fuseToFlowable() {
        return a.onAssembly(new t2(this.b, this.c));
    }

    @Override  // C7.h
    public oe.b source() {
        return this.b;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        u2 u20 = new u2(t0, this.c);
        this.b.subscribe(u20);
    }
}

