package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class m1 extends a {
    public m1(F f0) {
        super(f0);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        l1 l10 = new l1(h0);
        this.b.subscribe(l10);
    }
}

