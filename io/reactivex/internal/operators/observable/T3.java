package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class t3 extends a {
    public t3(F f0) {
        super(f0);
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        s3 s30 = new s3(h0);
        this.b.subscribe(s30);
    }
}

