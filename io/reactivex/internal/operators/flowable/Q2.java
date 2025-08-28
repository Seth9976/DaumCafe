package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import oe.b;
import oe.c;
import v7.j;

public final class q2 extends a {
    public final o d;
    public final int e;
    public final boolean f;

    public q2(j j0, o o0, int v, boolean z) {
        super(j0);
        this.d = o0;
        this.e = v;
        this.f = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        b b0;
        o2 o20 = new o2(this.e, this.f);
        try {
            b0 = (b)N.requireNonNull(this.d.apply(o20), "selector returned a null Publisher");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        b0.subscribe(new p2(c0, o20));
        this.c.subscribe(o20);
    }
}

