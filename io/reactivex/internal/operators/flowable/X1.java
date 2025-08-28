package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import v7.j;
import z7.a;

public final class x1 implements Callable {
    public final j b;

    public x1(j j0) {
        super();
        this.b = j0;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public a call() {
        return this.b.replay();
    }
}

