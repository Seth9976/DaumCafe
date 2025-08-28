package io.reactivex.internal.operators.observable;

import A7.c;
import A7.o;

public final class u1 implements o {
    public final c b;
    public final Object c;

    public u1(Object object0, c c0) {
        super();
        this.b = c0;
        this.c = object0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.b.apply(this.c, object0);
    }
}

