package com.google.common.collect;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

public final class r0 extends AbstractSet {
    public final CompactHashMap b;

    public r0(CompactHashMap compactHashMap0) {
        this.b = compactHashMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override
    public Iterator iterator() {
        return this.b.keySetIterator();
    }

    @Override
    public boolean remove(Object object0) {
        Map map0 = this.b.delegateOrNull();
        return map0 == null ? this.b.removeHelper(object0) != CompactHashMap.NOT_FOUND : map0.keySet().remove(object0);
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

