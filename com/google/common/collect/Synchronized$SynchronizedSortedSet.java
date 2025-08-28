package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

class Synchronized.SynchronizedSortedSet extends Synchronized.SynchronizedSet implements SortedSet {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedSortedSet(SortedSet sortedSet0, Object object0) {
        super(sortedSet0, object0);
    }

    @Override
    public Comparator comparator() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().comparator();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSet
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSet
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSet
    public Set delegate() {
        return this.delegate();
    }

    public SortedSet delegate() {
        return (SortedSet)super.delegate();
    }

    @Override
    public Object first() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().first();
    }

    @Override
    public SortedSet headSet(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedSet(this.delegate().headSet(object0), this.mutex);
    }

    @Override
    public Object last() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().last();
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedSet(this.delegate().subSet(object0, object1), this.mutex);
    }

    @Override
    public SortedSet tailSet(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedSet(this.delegate().tailSet(object0), this.mutex);
    }
}

