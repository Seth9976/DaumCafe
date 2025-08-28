package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

abstract class AbstractSortedSetMultimap extends AbstractSetMultimap implements w6 {
    private static final long serialVersionUID = 0x5FAAE81DE71C4A4L;

    public AbstractSortedSetMultimap(Map map0) {
        super(map0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set createCollection() {
        return this.createCollection();
    }

    public abstract SortedSet createCollection();

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection createUnmodifiableEmptyCollection() {
        return this.createUnmodifiableEmptyCollection();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set createUnmodifiableEmptyCollection() {
        return this.createUnmodifiableEmptyCollection();
    }

    public SortedSet createUnmodifiableEmptyCollection() {
        return this.unmodifiableCollectionSubclass(this.createCollection());
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Set get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet get(Object object0) {
        return (SortedSet)super.get(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Set removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet removeAll(Object object0) {
        return (SortedSet)super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Set replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet replaceValues(Object object0, Iterable iterable0) {
        return (SortedSet)super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection unmodifiableCollectionSubclass(Collection collection0) {
        return this.unmodifiableCollectionSubclass(collection0);
    }

    public SortedSet unmodifiableCollectionSubclass(Collection collection0) {
        return collection0 instanceof NavigableSet ? m6.unmodifiableNavigableSet(((NavigableSet)collection0)) : Collections.unmodifiableSortedSet(((SortedSet)collection0));
    }

    @Override  // com.google.common.collect.w6
    public abstract Comparator valueComparator();

    @Override  // com.google.common.collect.w6, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection values() {
        return super.values();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection wrapCollection(Object object0, Collection collection0) {
        return collection0 instanceof NavigableSet ? new y(this, object0, ((NavigableSet)collection0), null) : new A(this, object0, ((SortedSet)collection0), null);
    }
}

