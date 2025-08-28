package io.reactivex.internal.operators.maybe;

import oe.b;
import v7.q;
import v7.t;
import v7.w;

public final class p extends a {
    public final b c;

    public p(w w0, b b0) {
        super(w0);
        this.c = b0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        o o0 = new o(t0, this.c);
        ((q)this.b).subscribe(o0);
    }
}

