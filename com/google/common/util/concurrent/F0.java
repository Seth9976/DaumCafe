package com.google.common.util.concurrent;

public final class f0 implements X {
    public final i0 a;

    public f0(i0 i00) {
        super();
        this.a = i00;
    }

    @Override  // com.google.common.util.concurrent.X
    public x0 call(u0 u00, v0 v00) {
        v00.getDone(this.a.e);
        v00.getDone(this.a.f);
        v00.getDone(this.a.g);
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

