package io.reactivex.internal.operators.observable;

import A7.g;
import v7.H;

public final class y1 implements g {
    public final H b;

    public y1(H h0) {
        super();
        this.b = h0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        this.b.onError(throwable0);
    }
}

