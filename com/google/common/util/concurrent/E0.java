package com.google.common.util.concurrent;

public final class e0 implements Y {
    public final i0 a;

    public e0(i0 i00) {
        super();
        this.a = i00;
    }

    @Override  // com.google.common.util.concurrent.Y
    public Object call(u0 u00, v0 v00) {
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

