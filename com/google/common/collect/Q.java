package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;

public final class q extends t implements NavigableSet {
    public final AbstractMapBasedMultimap e;

    public q(AbstractMapBasedMultimap abstractMapBasedMultimap0, NavigableMap navigableMap0) {
        this.e = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, navigableMap0);
    }

    @Override  // com.google.common.collect.t
    public final SortedMap b() {
        return this.e();
    }

    @Override
    public Object ceiling(Object object0) {
        return this.e().ceilingKey(object0);
    }

    @Override
    public Iterator descendingIterator() {
        return this.descendingSet().iterator();
    }

    @Override
    public NavigableSet descendingSet() {
        NavigableMap navigableMap0 = this.e().descendingMap();
        return new q(this.e, navigableMap0);
    }

    public final NavigableMap e() {
        return (NavigableMap)(((SortedMap)this.b));
    }

    @Override
    public Object floor(Object object0) {
        return this.e().floorKey(object0);
    }

    public NavigableSet headSet(Object object0) {
        return this.headSet(object0, false);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        NavigableMap navigableMap0 = this.e().headMap(object0, z);
        return new q(this.e, navigableMap0);
    }

    @Override  // com.google.common.collect.t
    public SortedSet headSet(Object object0) {
        return this.headSet(object0);
    }

    @Override
    public Object higher(Object object0) {
        return this.e().higherKey(object0);
    }

    @Override
    public Object lower(Object object0) {
        return this.e().lowerKey(object0);
    }

    @Override
    public Object pollFirst() {
        return S2.c(this.iterator());
    }

    @Override
    public Object pollLast() {
        return S2.c(this.descendingIterator());
    }

    public NavigableSet subSet(Object object0, Object object1) {
        return this.subSet(object0, true, object1, false);
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        NavigableMap navigableMap0 = this.e().subMap(object0, z, object1, z1);
        return new q(this.e, navigableMap0);
    }

    @Override  // com.google.common.collect.t
    public SortedSet subSet(Object object0, Object object1) {
        return this.subSet(object0, object1);
    }

    public NavigableSet tailSet(Object object0) {
        return this.tailSet(object0, true);
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        NavigableMap navigableMap0 = this.e().tailMap(object0, z);
        return new q(this.e, navigableMap0);
    }

    @Override  // com.google.common.collect.t
    public SortedSet tailSet(Object object0) {
        return this.tailSet(object0);
    }
}

