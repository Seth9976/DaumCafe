package com.google.common.collect;

import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

final class DescendingImmutableSortedMultiset extends ImmutableSortedMultiset {
    private final transient ImmutableSortedMultiset forward;

    public DescendingImmutableSortedMultiset(ImmutableSortedMultiset immutableSortedMultiset0) {
        super();
        this.forward = immutableSortedMultiset0;
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public int count(Object object0) {
        return this.forward.count(object0);
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedMultiset descendingMultiset() {
        return this.forward;
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public s6 descendingMultiset() {
        return this.descendingMultiset();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedSet elementSet() {
        return this.forward.elementSet().descendingSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public NavigableSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public Set elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public SortedSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public i5 firstEntry() {
        return this.forward.lastEntry();
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public i5 getEntry(int v) {
        return (i5)this.forward.entrySet().asList().reverse().get(v);
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedMultiset headMultiset(Object object0, BoundType boundType0) {
        return this.forward.tailMultiset(object0, boundType0).descendingMultiset();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public s6 headMultiset(Object object0, BoundType boundType0) {
        return this.headMultiset(object0, boundType0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public i5 lastEntry() {
        return this.forward.firstEntry();
    }

    @Override  // com.google.common.collect.s6, com.google.common.collect.j5
    public int size() {
        return this.forward.size();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedMultiset tailMultiset(Object object0, BoundType boundType0) {
        return this.forward.headMultiset(object0, boundType0).descendingMultiset();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public s6 tailMultiset(Object object0, BoundType boundType0) {
        return this.tailMultiset(object0, boundType0);
    }
}

