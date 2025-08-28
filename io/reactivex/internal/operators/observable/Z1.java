package io.reactivex.internal.operators.observable;

import A7.g;
import v7.H;

public final class z1 implements g {
    public final H b;

    public z1(H h0) {
        super();
        this.b = h0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.b.onNext(object0);
    }
}

