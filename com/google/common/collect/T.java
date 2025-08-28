package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

public class t extends o implements SortedSet {
    public final AbstractMapBasedMultimap d;

    public t(AbstractMapBasedMultimap abstractMapBasedMultimap0, SortedMap sortedMap0) {
        this.d = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, sortedMap0);
    }

    public SortedMap b() {
        return (SortedMap)this.b;
    }

    @Override
    public Comparator comparator() {
        return this.b().comparator();
    }

    @Override
    public Object first() {
        return this.b().firstKey();
    }

    @Override
    public SortedSet headSet(Object object0) {
        SortedMap sortedMap0 = this.b().headMap(object0);
        return new t(this.d, sortedMap0);
    }

    @Override
    public Object last() {
        return this.b().lastKey();
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        SortedMap sortedMap0 = this.b().subMap(object0, object1);
        return new t(this.d, sortedMap0);
    }

    @Override
    public SortedSet tailSet(Object object0) {
        SortedMap sortedMap0 = this.b().tailMap(object0);
        return new t(this.d, sortedMap0);
    }
}

