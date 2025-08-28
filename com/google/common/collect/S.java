package com.google.common.collect;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public class s extends l implements SortedMap {
    public SortedSet g;
    public final AbstractMapBasedMultimap h;

    public s(AbstractMapBasedMultimap abstractMapBasedMultimap0, SortedMap sortedMap0) {
        this.h = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, sortedMap0);
    }

    public SortedSet c() {
        SortedMap sortedMap0 = this.d();
        return new t(this.h, sortedMap0);
    }

    @Override
    public Comparator comparator() {
        return this.d().comparator();
    }

    @Override  // com.google.common.collect.S4
    public Set createKeySet() {
        return this.c();
    }

    public SortedMap d() {
        return (SortedMap)this.e;
    }

    @Override
    public Object firstKey() {
        return this.d().firstKey();
    }

    @Override
    public SortedMap headMap(Object object0) {
        SortedMap sortedMap0 = this.d().headMap(object0);
        return new s(this.h, sortedMap0);
    }

    @Override  // com.google.common.collect.l
    public Set keySet() {
        return this.keySet();
    }

    public SortedSet keySet() {
        SortedSet sortedSet0 = this.g;
        if(sortedSet0 == null) {
            sortedSet0 = this.c();
            this.g = sortedSet0;
        }
        return sortedSet0;
    }

    @Override
    public Object lastKey() {
        return this.d().lastKey();
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        SortedMap sortedMap0 = this.d().subMap(object0, object1);
        return new s(this.h, sortedMap0);
    }

    @Override
    public SortedMap tailMap(Object object0) {
        SortedMap sortedMap0 = this.d().tailMap(object0);
        return new s(this.h, sortedMap0);
    }
}

