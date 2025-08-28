package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

public final class e6 extends g6 implements NavigableSet {
    @Override
    public Object ceiling(Object object0) {
        return D2.find(((NavigableSet)this.b).tailSet(object0, true), this.c, null);
    }

    @Override
    public Iterator descendingIterator() {
        return S2.filter(((NavigableSet)this.b).descendingIterator(), this.c);
    }

    @Override
    public NavigableSet descendingSet() {
        return m6.filter(((NavigableSet)this.b).descendingSet(), this.c);
    }

    @Override
    public Object floor(Object object0) {
        return S2.find(((NavigableSet)this.b).headSet(object0, true).descendingIterator(), this.c, null);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        return m6.filter(((NavigableSet)this.b).headSet(object0, z), this.c);
    }

    @Override
    public Object higher(Object object0) {
        return D2.find(((NavigableSet)this.b).tailSet(object0, false), this.c, null);
    }

    @Override  // com.google.common.collect.g6
    public Object last() {
        return S2.find(((NavigableSet)this.b).descendingIterator(), this.c);
    }

    @Override
    public Object lower(Object object0) {
        return S2.find(((NavigableSet)this.b).headSet(object0, false).descendingIterator(), this.c, null);
    }

    @Override
    public Object pollFirst() {
        return D2.a(((NavigableSet)this.b), this.c);
    }

    @Override
    public Object pollLast() {
        return D2.a(((NavigableSet)this.b).descendingSet(), this.c);
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return m6.filter(((NavigableSet)this.b).subSet(object0, z, object1, z1), this.c);
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        return m6.filter(((NavigableSet)this.b).tailSet(object0, z), this.c);
    }
}

