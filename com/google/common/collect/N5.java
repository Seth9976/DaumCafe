package com.google.common.collect;

import com.google.common.math.d;
import java.util.Iterator;
import java.util.Set;

public final class n5 extends x5 {
    public final j5 b;
    public final j5 c;

    public n5(j5 j50, j5 j51) {
        this.b = j50;
        this.c = j51;
        super();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return this.b.contains(object0) || this.c.contains(object0);
    }

    @Override  // com.google.common.collect.x5
    public int count(Object object0) {
        int v = this.b.count(object0);
        return this.c.count(object0) + v;
    }

    @Override  // com.google.common.collect.K
    public final Set createElementSet() {
        return m6.union(this.b.elementSet(), this.c.elementSet());
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        return new k5(this, this.b.entrySet().iterator(), this.c.entrySet().iterator(), 1);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return this.b.isEmpty() && this.c.isEmpty();
    }

    @Override  // com.google.common.collect.x5
    public int size() {
        return d.saturatedAdd(this.b.size(), this.c.size());
    }
}

