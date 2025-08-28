package io.reactivex.internal.operators.observable;

import D7.a;
import java.util.concurrent.Callable;
import v7.A;

public final class r1 implements Callable {
    public final A b;
    public final int c;

    public r1(A a0, int v) {
        super();
        this.b = a0;
        this.c = v;
    }

    public a call() {
        return this.b.replay(this.c);
    }

    @Override
    public Object call() {
        return this.call();
    }
}

