package io.reactivex.internal.functions;

import A7.q;

public final class s implements q {
    public final Object b;

    public s(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        return N.equals(object0, this.b);
    }
}

