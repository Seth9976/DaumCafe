package com.google.common.util.concurrent;

public final class a0 implements X {
    public final d0 a;

    public a0(d0 d00) {
        super();
        this.a = d00;
    }

    @Override  // com.google.common.util.concurrent.X
    public x0 call(u0 u00, v0 v00) {
        v00.getDone(this.a.e);
        v00.getDone(this.a.f);
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

