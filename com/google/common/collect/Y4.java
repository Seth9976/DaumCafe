package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

public final class y4 extends u4 implements SortedSet {
    public final z4 d;

    public y4(z4 z40) {
        this.d = z40;
        super(z40);
    }

    @Override
    public Comparator comparator() {
        return ((SortedMap)this.d.e).comparator();
    }

    @Override
    public Object first() {
        return this.d.firstKey();
    }

    @Override
    public SortedSet headSet(Object object0) {
        return (SortedSet)this.d.headMap(object0).keySet();
    }

    @Override
    public Object last() {
        return this.d.lastKey();
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        return (SortedSet)this.d.subMap(object0, object1).keySet();
    }

    @Override
    public SortedSet tailSet(Object object0) {
        return (SortedSet)this.d.tailMap(object0).keySet();
    }
}

