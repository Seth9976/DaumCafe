package io.reactivex.internal.operators.mixed;

import A7.o;
import com.bumptech.glide.h;
import v7.A;
import v7.a;
import v7.d;

public final class q extends a {
    public final A b;
    public final o c;
    public final boolean d;

    public q(A a0, o o0, boolean z) {
        super();
        this.b = a0;
        this.c = o0;
        this.d = z;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        A a0 = this.b;
        o o0 = this.c;
        if(!h.d0(a0, o0, d0)) {
            a0.subscribe(new p(d0, o0, this.d));
        }
    }
}

