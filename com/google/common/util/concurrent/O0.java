package com.google.common.util.concurrent;

public final class o0 implements Y {
    public final s0 a;

    public o0(s0 s00) {
        super();
        this.a = s00;
    }

    @Override  // com.google.common.util.concurrent.Y
    public Object call(u0 u00, v0 v00) {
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

