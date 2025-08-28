package io.reactivex.internal.operators.maybe;

import v7.q;
import v7.t;
import v7.w;

public final class p0 extends a {
    public p0(w w0) {
        super(w0);
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        o0 o00 = new o0(t0);
        ((q)this.b).subscribe(o00);
    }
}

