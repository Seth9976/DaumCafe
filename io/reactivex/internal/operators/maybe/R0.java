package io.reactivex.internal.operators.maybe;

import C7.c;
import C7.f;
import F7.a;
import v7.N;
import v7.Q;
import v7.q;
import v7.w;

public final class r0 extends N implements c, f {
    public final w b;

    public r0(w w0) {
        super();
        this.b = w0;
    }

    @Override  // C7.c
    public q fuseToMaybe() {
        return a.onAssembly(new p0(this.b));
    }

    @Override  // C7.f
    public w source() {
        return this.b;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        q0 q00 = new q0(q0);
        ((q)this.b).subscribe(q00);
    }
}

