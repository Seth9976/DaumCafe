package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

final class DescendingImmutableSortedSet extends ImmutableSortedSet {
    private final ImmutableSortedSet forward;

    public DescendingImmutableSortedSet(ImmutableSortedSet immutableSortedSet0) {
        super(H5.from(immutableSortedSet0.comparator()).reverse());
        this.forward = immutableSortedSet0;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object ceiling(Object object0) {
        return this.forward.floor(object0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.forward.contains(object0);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 descendingIterator() {
        return this.forward.iterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator descendingIterator() {
        return this.descendingIterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet descendingSet() {
        return this.forward;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public NavigableSet descendingSet() {
        return this.descendingSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object floor(Object object0) {
        return this.forward.ceiling(object0);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
        return this.forward.tailSet(object0, z).descendingSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object higher(Object object0) {
        return this.forward.lower(object0);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public int indexOf(Object object0) {
        int v = this.forward.indexOf(object0);
        return v == -1 ? -1 : this.size() - 1 - v;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 iterator() {
        return this.forward.descendingIterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object lower(Object object0) {
        return this.forward.higher(object0);
    }

    @Override
    public int size() {
        return this.forward.size();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
        return this.forward.subSet(object1, z1, object0, z).descendingSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
        return this.forward.headSet(object0, z).descendingSet();
    }
}

