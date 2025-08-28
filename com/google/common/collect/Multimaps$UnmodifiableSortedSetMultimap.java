package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

class Multimaps.UnmodifiableSortedSetMultimap extends Multimaps.UnmodifiableSetMultimap implements w6 {
    private static final long serialVersionUID;

    public Multimaps.UnmodifiableSortedSetMultimap(w6 w60) {
        super(w60);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap
    public U4 delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap
    public U5 delegate() {
        return this.delegate();
    }

    public w6 delegate() {
        return (w6)super.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Set get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet get(Object object0) {
        return Collections.unmodifiableSortedSet(this.delegate().get(object0));
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Set removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableSetMultimap, com.google.common.collect.w6
    public Set replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.w6
    public Comparator valueComparator() {
        return this.delegate().valueComparator();
    }
}

