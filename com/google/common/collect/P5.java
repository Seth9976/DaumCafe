package com.google.common.collect;

import java.util.Iterator;

public final class p5 extends x5 {
    public final j5 b;
    public final j5 c;

    public p5(j5 j50, j5 j51) {
        this.b = j50;
        this.c = j51;
        super();
    }

    @Override  // com.google.common.collect.x5
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.x5
    public int count(Object object0) {
        int v = this.b.count(object0);
        return v == 0 ? 0 : Math.max(0, v - this.c.count(object0));
    }

    @Override  // com.google.common.collect.x5
    public final int distinctElements() {
        return S2.size(this.entryIterator());
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        return new o5(this, this.b.entrySet().iterator(), 0);
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        return new o5(this, this.b.entrySet().iterator(), 1);
    }
}

