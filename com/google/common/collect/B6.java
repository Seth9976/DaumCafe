package com.google.common.collect;

import java.util.AbstractSet;
import java.util.BitSet;
import java.util.Iterator;

public final class b6 extends AbstractSet {
    public final BitSet b;
    public final j0 c;

    public b6(j0 j00, BitSet bitSet0) {
        this.c = j00;
        this.b = bitSet0;
        super();
    }

    @Override
    public boolean contains(Object object0) {
        Integer integer0 = (Integer)((c6)this.c.f).c.get(object0);
        return integer0 != null && this.b.get(((int)integer0));
    }

    @Override
    public Iterator iterator() {
        return new a6(this);
    }

    @Override
    public int size() {
        return ((c6)this.c.f).b;
    }
}

