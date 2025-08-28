package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

public final class y extends A implements NavigableSet {
    public final AbstractMapBasedMultimap h;

    public y(AbstractMapBasedMultimap abstractMapBasedMultimap0, Object object0, NavigableSet navigableSet0, v v0) {
        this.h = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, object0, navigableSet0, v0);
    }

    @Override
    public Object ceiling(Object object0) {
        return this.g().ceiling(object0);
    }

    @Override
    public Iterator descendingIterator() {
        return new u(this, this.g().descendingIterator());
    }

    @Override
    public NavigableSet descendingSet() {
        return this.h(this.g().descendingSet());
    }

    @Override  // com.google.common.collect.A
    public final SortedSet f() {
        return this.g();
    }

    @Override
    public Object floor(Object object0) {
        return this.g().floor(object0);
    }

    public final NavigableSet g() {
        return (NavigableSet)(((SortedSet)this.c));
    }

    public final y h(NavigableSet navigableSet0) {
        v v0 = this.d;
        if(v0 == null) {
            v0 = this;
        }
        return new y(this.h, this.b, navigableSet0, v0);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        return this.h(this.g().headSet(object0, z));
    }

    @Override
    public Object higher(Object object0) {
        return this.g().higher(object0);
    }

    @Override
    public Object lower(Object object0) {
        return this.g().lower(object0);
    }

    @Override
    public Object pollFirst() {
        return S2.c(this.iterator());
    }

    @Override
    public Object pollLast() {
        return S2.c(this.descendingIterator());
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return this.h(this.g().subSet(object0, z, object1, z1));
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        return this.h(this.g().tailSet(object0, z));
    }
}

