package io.reactivex.internal.functions;

import A7.q;

public final class n implements q {
    public final Class b;

    public n(Class class0) {
        super();
        this.b = class0;
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        return this.b.isInstance(object0);
    }
}

