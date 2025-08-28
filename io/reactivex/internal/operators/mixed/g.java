package io.reactivex.internal.operators.mixed;

import A7.o;
import v7.a;
import v7.d;
import v7.j;

public final class g extends a {
    public final j b;
    public final o c;
    public final boolean d;

    public g(j j0, o o0, boolean z) {
        super();
        this.b = j0;
        this.c = o0;
        this.d = z;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        f f0 = new f(d0, this.c, this.d);
        this.b.subscribe(f0);
    }
}

