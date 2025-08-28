package io.reactivex.internal.operators.maybe;

import C7.f;
import v7.N;
import v7.Q;
import v7.q;
import v7.w;

public final class k extends N implements f {
    public final w b;

    public k(w w0) {
        super();
        this.b = w0;
    }

    @Override  // C7.f
    public w source() {
        return this.b;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        j j0 = new j(q0);
        ((q)this.b).subscribe(j0);
    }
}

