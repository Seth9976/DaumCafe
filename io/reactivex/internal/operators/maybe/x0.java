package io.reactivex.internal.operators.maybe;

import C7.f;
import v7.N;
import v7.Q;
import v7.q;
import v7.w;

public final class X0 extends N implements f {
    public final w b;
    public final Object c;

    public X0(w w0, Object object0) {
        super();
        this.b = w0;
        this.c = object0;
    }

    @Override  // C7.f
    public w source() {
        return this.b;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        W0 w00 = new W0(q0, this.c);
        ((q)this.b).subscribe(w00);
    }
}

