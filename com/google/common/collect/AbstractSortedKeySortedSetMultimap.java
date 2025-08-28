package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

abstract class AbstractSortedKeySortedSetMultimap extends AbstractSortedSetMultimap {
    public AbstractSortedKeySortedSetMultimap(SortedMap sortedMap0) {
        super(sortedMap0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Map asMap() {
        return this.asMap();
    }

    public SortedMap asMap() {
        return (SortedMap)super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Map backingMap() {
        return this.backingMap();
    }

    public SortedMap backingMap() {
        return (SortedMap)super.backingMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Set createKeySet() {
        return this.createMaybeNavigableKeySet();
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public Set keySet() {
        return this.keySet();
    }

    public SortedSet keySet() {
        return (SortedSet)super.keySet();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public abstract Comparator valueComparator();
}

