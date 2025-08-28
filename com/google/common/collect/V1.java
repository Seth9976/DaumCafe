package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

public abstract class v1 extends A1 implements NavigableSet {
    @Override
    public Object ceiling(Object object0) {
        return ((f4)this).b.ceiling(object0);
    }

    @Override
    public Iterator descendingIterator() {
        return ((f4)this).b.descendingIterator();
    }

    @Override
    public NavigableSet descendingSet() {
        return ((f4)this).b.descendingSet();
    }

    @Override
    public Object floor(Object object0) {
        return ((f4)this).b.floor(object0);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        return ((f4)this).b.headSet(object0, z);
    }

    @Override
    public Object higher(Object object0) {
        return ((f4)this).b.higher(object0);
    }

    @Override
    public Object lower(Object object0) {
        return ((f4)this).b.lower(object0);
    }

    @Override
    public Object pollFirst() {
        return ((f4)this).b.pollFirst();
    }

    @Override
    public Object pollLast() {
        return ((f4)this).b.pollLast();
    }

    @Override  // com.google.common.collect.A1
    public final SortedSet standardSubSet(Object object0, Object object1) {
        return this.subSet(object0, true, object1, false);
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return ((f4)this).b.subSet(object0, z, object1, z1);
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        return ((f4)this).b.tailSet(object0, z);
    }
}

