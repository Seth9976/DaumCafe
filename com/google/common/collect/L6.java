package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;

public final class l6 extends AbstractSet {
    public final ImmutableMap b;
    public final int c;

    public l6(ImmutableMap immutableMap0, int v) {
        super();
        this.b = immutableMap0;
        this.c = v;
    }

    @Override
    public boolean contains(Object object0) {
        Integer integer0 = (Integer)this.b.get(object0);
        return integer0 != null && (1 << ((int)integer0) & this.c) != 0;
    }

    @Override
    public Iterator iterator() {
        return new k6(this);
    }

    @Override
    public int size() {
        return Integer.bitCount(this.c);
    }
}

