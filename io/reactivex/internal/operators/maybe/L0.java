package io.reactivex.internal.operators.maybe;

import v7.q;
import v7.t;
import v7.w;

public final class l0 extends a {
    public l0(w w0) {
        super(w0);
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        k0 k00 = new k0(t0);
        ((q)this.b).subscribe(k00);
    }
}

