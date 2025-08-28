package com.google.common.util.concurrent;

public final class K implements B {
    public final Q a;
    public final x0 b;

    public K(x0 x00, Q q0) {
        super();
        this.b = x00;
        this.a = q0;
    }

    @Override  // com.google.common.util.concurrent.B
    public l1 apply(Object object0) {
        return this.b.b.applyAsyncClosingFunction(this.a, object0);
    }

    @Override
    public String toString() {
        return this.a.toString();
    }
}

