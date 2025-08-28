package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.internal.functions.N;

public final class y0 implements o {
    public final z0 b;

    public y0(z0 z00) {
        super();
        this.b = z00;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.c.apply(new Object[]{object0}), "The zipper returned a null value");
    }
}

