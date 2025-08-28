package io.reactivex.internal.operators.maybe;

import v7.q;
import v7.t;
import v7.w;

public final class j0 extends a {
    public j0(w w0) {
        super(w0);
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        i0 i00 = new i0(t0);
        ((q)this.b).subscribe(i00);
    }
}

