package com.google.common.util.concurrent;

public final class Z implements Y {
    public final d0 a;

    public Z(d0 d00) {
        super();
        this.a = d00;
    }

    @Override  // com.google.common.util.concurrent.Y
    public Object call(u0 u00, v0 v00) {
        v00.getDone(this.a.e);
        v00.getDone(this.a.f);
        throw null;
    }

    @Override
    public String toString() {
        throw null;
    }
}

