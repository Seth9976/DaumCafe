package com.google.common.util.concurrent;

public final class J implements B {
    public final x0 a;

    public J(x0 x00) {
        super();
        this.a = x00;
    }

    @Override  // com.google.common.util.concurrent.B
    public l1 apply(Object object0) {
        return this.a.b.applyClosingFunction(null, object0);
    }

    @Override
    public String toString() {
        throw null;
    }
}

