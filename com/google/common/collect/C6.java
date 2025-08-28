package com.google.common.collect;

import com.google.common.math.d;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

public final class c6 extends AbstractSet {
    public final int b;
    public final ImmutableMap c;

    public c6(ImmutableMap immutableMap0, int v) {
        this.b = v;
        this.c = immutableMap0;
        super();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Set && ((Set)object0).size() == this.b && this.c.keySet().containsAll(((Set)object0));
    }

    @Override
    public Iterator iterator() {
        return new j0(this);
    }

    @Override
    public int size() {
        return d.binomial(this.c.size(), this.b);
    }

    @Override
    public String toString() {
        return "Sets.combinations(" + this.c.keySet() + ", " + this.b + ")";
    }
}

