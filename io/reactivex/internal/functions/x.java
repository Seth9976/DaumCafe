package io.reactivex.internal.functions;

import A7.o;
import java.util.concurrent.Callable;

public final class x implements o, Callable {
    public final Object b;

    public x(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.b;
    }

    @Override
    public Object call() {
        return this.b;
    }
}

