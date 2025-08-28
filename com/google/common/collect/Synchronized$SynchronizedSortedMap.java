package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;

class Synchronized.SynchronizedSortedMap extends Synchronized.SynchronizedMap implements SortedMap {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedSortedMap(SortedMap sortedMap0, Object object0) {
        super(sortedMap0, object0);
    }

    @Override
    public Comparator comparator() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().comparator();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Map delegate() {
        return this.delegate();
    }

    public SortedMap delegate() {
        return (SortedMap)super.delegate();
    }

    @Override
    public Object firstKey() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().firstKey();
    }

    @Override
    public SortedMap headMap(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedMap(this.delegate().headMap(object0), this.mutex);
    }

    @Override
    public Object lastKey() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().lastKey();
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedMap(this.delegate().subMap(object0, object1), this.mutex);
    }

    @Override
    public SortedMap tailMap(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSortedMap(this.delegate().tailMap(object0), this.mutex);
    }
}

