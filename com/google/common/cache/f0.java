package com.google.common.cache;

public final class f0 extends U {
    public final int c;

    public f0(Object object0, int v) {
        super(object0);
        this.c = v;
    }

    @Override  // com.google.common.cache.U
    public int getWeight() {
        return this.c;
    }
}

