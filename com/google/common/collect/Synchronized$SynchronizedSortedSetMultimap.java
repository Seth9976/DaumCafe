package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

class Synchronized.SynchronizedSortedSetMultimap extends Synchronized.SynchronizedSetMultimap implements w6 {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedSortedSetMultimap(w6 w60, Object object0) {
        super(w60, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap
    public U4 delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap
    public U5 delegate() {
        return this.delegate();
    }

    public w6 delegate() {
        return (w6)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Set get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet get(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedSet(this.delegate().get(object0), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Set removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet removeAll(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeAll(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSetMultimap, com.google.common.collect.w6
    public Set replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.w6
    public SortedSet replaceValues(Object object0, Iterable iterable0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.w6
    public Comparator valueComparator() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().valueComparator();
    }
}

