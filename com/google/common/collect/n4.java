package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;

public class N4 extends L4 implements SortedMap {
    public SortedMap b() {
        return (SortedMap)this.b;
    }

    @Override
    public Comparator comparator() {
        return this.b().comparator();
    }

    @Override
    public Object firstKey() {
        return this.b().firstKey();
    }

    @Override
    public SortedMap headMap(Object object0) {
        return T4.transformEntries(this.b().headMap(object0), this.c);
    }

    @Override
    public Object lastKey() {
        return this.b().lastKey();
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        return T4.transformEntries(this.b().subMap(object0, object1), this.c);
    }

    @Override
    public SortedMap tailMap(Object object0) {
        return T4.transformEntries(this.b().tailMap(object0), this.c);
    }
}

