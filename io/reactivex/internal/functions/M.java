package io.reactivex.internal.functions;

import A7.o;

public final class m implements o {
    public final Class b;

    public m(Class class0) {
        super();
        this.b = class0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.b.cast(object0);
    }
}

