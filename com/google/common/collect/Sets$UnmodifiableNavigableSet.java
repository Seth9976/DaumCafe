package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

final class Sets.UnmodifiableNavigableSet extends A1 implements Serializable, NavigableSet {
    private final NavigableSet delegate;
    private transient Sets.UnmodifiableNavigableSet descendingSet;
    private static final long serialVersionUID;
    private final SortedSet unmodifiableDelegate;

    public Sets.UnmodifiableNavigableSet(NavigableSet navigableSet0) {
        super();
        this.delegate = (NavigableSet)j0.checkNotNull(navigableSet0);
        this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet0);
    }

    @Override
    public Object ceiling(Object object0) {
        return this.delegate.ceiling(object0);
    }

    @Override  // com.google.common.collect.y1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.y1
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.y1
    public Set delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.A1
    public SortedSet delegate() {
        return this.unmodifiableDelegate;
    }

    @Override
    public Iterator descendingIterator() {
        return S2.unmodifiableIterator(this.delegate.descendingIterator());
    }

    @Override
    public NavigableSet descendingSet() {
        Sets.UnmodifiableNavigableSet sets$UnmodifiableNavigableSet0 = this.descendingSet;
        if(sets$UnmodifiableNavigableSet0 == null) {
            sets$UnmodifiableNavigableSet0 = new Sets.UnmodifiableNavigableSet(this.delegate.descendingSet());
            this.descendingSet = sets$UnmodifiableNavigableSet0;
            sets$UnmodifiableNavigableSet0.descendingSet = this;
        }
        return sets$UnmodifiableNavigableSet0;
    }

    @Override
    public Object floor(Object object0) {
        return this.delegate.floor(object0);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        return m6.unmodifiableNavigableSet(this.delegate.headSet(object0, z));
    }

    @Override
    public Object higher(Object object0) {
        return this.delegate.higher(object0);
    }

    @Override
    public Object lower(Object object0) {
        return this.delegate.lower(object0);
    }

    @Override
    public Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return m6.unmodifiableNavigableSet(this.delegate.subSet(object0, z, object1, z1));
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        return m6.unmodifiableNavigableSet(this.delegate.tailSet(object0, z));
    }
}

