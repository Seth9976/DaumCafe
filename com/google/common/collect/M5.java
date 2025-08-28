package com.google.common.collect;

import java.util.Iterator;
import java.util.Set;

public final class m5 extends x5 {
    public final j5 b;
    public final j5 c;

    public m5(j5 j50, j5 j51) {
        this.b = j50;
        this.c = j51;
        super();
    }

    @Override  // com.google.common.collect.x5
    public int count(Object object0) {
        int v = this.b.count(object0);
        return v == 0 ? 0 : Math.min(v, this.c.count(object0));
    }

    @Override  // com.google.common.collect.K
    public final Set createElementSet() {
        return m6.intersection(this.b.elementSet(), this.c.elementSet());
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        return new j0(this.b.entrySet().iterator(), 3, this);
    }
}

