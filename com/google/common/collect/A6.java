package com.google.common.collect;

public final class a6 extends h {
    public int d;
    public final b6 e;

    public a6(b6 b60) {
        this.e = b60;
        super();
        this.d = -1;
    }

    @Override  // com.google.common.collect.h
    public final Object computeNext() {
        b6 b60 = this.e;
        int v = b60.b.nextSetBit(this.d + 1);
        this.d = v;
        if(v == -1) {
            this.a();
            return null;
        }
        return ((c6)b60.c.f).c.keySet().asList().get(this.d);
    }
}

