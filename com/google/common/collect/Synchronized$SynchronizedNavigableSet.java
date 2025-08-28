package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

class Synchronized.SynchronizedNavigableSet extends Synchronized.SynchronizedSortedSet implements NavigableSet {
    transient NavigableSet descendingSet;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedNavigableSet(NavigableSet navigableSet0, Object object0) {
        super(navigableSet0, object0);
    }

    @Override
    public Object ceiling(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().ceiling(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public Collection delegate() {
        return this.delegate();
    }

    public NavigableSet delegate() {
        return (NavigableSet)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public Set delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public SortedSet delegate() {
        return this.delegate();
    }

    @Override
    public Iterator descendingIterator() {
        return this.delegate().descendingIterator();
    }

    @Override
    public NavigableSet descendingSet() {
        NavigableSet navigableSet1;
        NavigableSet navigableSet0;
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            navigableSet0 = this.descendingSet;
            if(navigableSet0 == null) {
                navigableSet1 = new Synchronized.SynchronizedNavigableSet(this.delegate().descendingSet(), this.mutex);
                this.descendingSet = navigableSet1;
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(object0);
        return navigableSet1;
    label_12:
        __monitor_exit(object0);
        return navigableSet0;
    }

    @Override
    public Object floor(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().floor(object0);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableSet(this.delegate().headSet(object0, z), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public SortedSet headSet(Object object0) {
        return this.headSet(object0, false);
    }

    @Override
    public Object higher(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().higher(object0);
    }

    @Override
    public Object lower(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().lower(object0);
    }

    @Override
    public Object pollFirst() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().pollFirst();
    }

    @Override
    public Object pollLast() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().pollLast();
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableSet(this.delegate().subSet(object0, z, object1, z1), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public SortedSet subSet(Object object0, Object object1) {
        return this.subSet(object0, true, object1, false);
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableSet(this.delegate().tailSet(object0, z), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedSet
    public SortedSet tailSet(Object object0) {
        return this.tailSet(object0, true);
    }
}

