package com.google.common.util.concurrent;

public final class k0 implements X {
    public final n0 a;

    public k0(n0 n00) {
        super();
        this.a = n00;
    }

    @Override  // com.google.common.util.concurrent.X
    public x0 call(u0 u00, v0 v00) {
        v00.getDone(this.a.e);
        v00.getDone(this.a.f);
        v00.getDone(this.a.g);
        v00.getDone(this.a.h);
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

