package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import java.util.Iterator;
import java.util.Set;

public final class v5 extends x5 {
    public final j5 b;
    public final k0 c;

    public v5(j5 j50, k0 k00) {
        super();
        this.b = (j5)j0.checkNotNull(j50);
        this.c = (k0)j0.checkNotNull(k00);
    }

    @Override  // com.google.common.collect.K
    public int add(Object object0, int v) {
        j0.checkArgument(this.c.apply(object0), "Element %s does not match predicate %s", object0, this.c);
        return this.b.add(object0, v);
    }

    @Override  // com.google.common.collect.x5
    public int count(Object object0) {
        int v = this.b.count(object0);
        return v > 0 && this.c.apply(object0) ? v : 0;
    }

    @Override  // com.google.common.collect.K
    public final Set createElementSet() {
        return m6.filter(this.b.elementSet(), this.c);
    }

    @Override  // com.google.common.collect.K
    public final Set createEntrySet() {
        return m6.filter(this.b.entrySet(), new u5(this));
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        throw new AssertionError("should never be called");
    }

    public x7 iterator() {
        return S2.filter(this.b.iterator(), this.c);
    }

    @Override  // com.google.common.collect.x5
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // com.google.common.collect.K
    public int remove(Object object0, int v) {
        V6.f(v, "occurrences");
        if(v == 0) {
            return this.count(object0);
        }
        return this.contains(object0) ? this.b.remove(object0, v) : 0;
    }
}

