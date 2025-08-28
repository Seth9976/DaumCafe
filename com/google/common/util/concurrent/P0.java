package com.google.common.util.concurrent;

public final class p0 implements X {
    public final s0 a;

    public p0(s0 s00) {
        super();
        this.a = s00;
    }

    @Override  // com.google.common.util.concurrent.X
    public x0 call(u0 u00, v0 v00) {
        v00.getDone(this.a.e);
        v00.getDone(this.a.f);
        v00.getDone(this.a.g);
        v00.getDone(this.a.h);
        v00.getDone(this.a.i);
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

