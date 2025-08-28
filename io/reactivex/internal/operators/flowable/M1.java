package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class m1 extends a {
    public m1(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        l1 l10 = new l1(c0);
        this.c.subscribe(l10);
    }
}

