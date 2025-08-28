package io.reactivex.internal.functions;

import A7.e;
import A7.q;

public final class k implements q {
    public final e b;

    public k(e e0) {
        super();
        this.b = e0;
    }

    @Override  // A7.q
    public boolean test(Object object0) {
        return !this.b.getAsBoolean();
    }
}

