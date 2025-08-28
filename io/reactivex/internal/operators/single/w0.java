package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.internal.functions.N;

public final class w0 implements o {
    public final x0 b;

    public w0(x0 x00) {
        super();
        this.b = x00;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.c.apply(new Object[]{object0}), "The zipper returned a null value");
    }
}

