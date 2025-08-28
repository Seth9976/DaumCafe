package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class e1 extends j {
    public final b c;

    public e1(b b0) {
        super();
        this.c = b0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        this.c.subscribe(c0);
    }
}

