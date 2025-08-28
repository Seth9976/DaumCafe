package io.reactivex.internal.operators.maybe;

import C7.c;
import v7.a;
import v7.d;
import v7.q;
import v7.w;

public final class n0 extends a implements c {
    public final w b;

    public n0(w w0) {
        super();
        this.b = w0;
    }

    @Override  // C7.c
    public q fuseToMaybe() {
        return F7.a.onAssembly(new l0(this.b));
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        m0 m00 = new m0(d0);
        ((q)this.b).subscribe(m00);
    }
}

