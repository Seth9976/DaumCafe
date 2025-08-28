package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import v7.j;
import z7.a;

public final class r1 implements Callable {
    public final j b;
    public final int c;

    public r1(j j0, int v) {
        super();
        this.b = j0;
        this.c = v;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public a call() {
        return this.b.replay(this.c);
    }
}

