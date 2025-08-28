package io.reactivex.internal.operators.flowable;

import io.reactivex.subscribers.d;
import java.util.concurrent.Callable;
import oe.c;
import v7.j;

public final class z extends a {
    public final Callable d;
    public final Callable e;

    public z(j j0, Callable callable0, Callable callable1) {
        super(j0);
        this.d = callable0;
        this.e = callable1;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        y y0 = new y(new d(c0), this.e, this.d);
        this.c.subscribe(y0);
    }
}

