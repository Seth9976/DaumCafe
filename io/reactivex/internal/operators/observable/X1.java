package io.reactivex.internal.operators.observable;

import A7.a;
import v7.H;

public final class x1 implements a {
    public final H b;

    public x1(H h0) {
        super();
        this.b = h0;
    }

    @Override  // A7.a
    public void run() {
        this.b.onComplete();
    }
}

