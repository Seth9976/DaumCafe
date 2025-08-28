package com.google.common.collect;

import java.util.AbstractCollection;
import java.util.Iterator;

public final class t0 extends AbstractCollection {
    public final CompactHashMap b;

    public t0(CompactHashMap compactHashMap0) {
        this.b = compactHashMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public Iterator iterator() {
        return this.b.valuesIterator();
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

