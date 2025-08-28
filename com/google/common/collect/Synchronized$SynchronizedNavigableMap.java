package com.google.common.collect;

import java.util.Map.Entry;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

class Synchronized.SynchronizedNavigableMap extends Synchronized.SynchronizedSortedMap implements NavigableMap {
    transient NavigableSet descendingKeySet;
    transient NavigableMap descendingMap;
    transient NavigableSet navigableKeySet;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedNavigableMap(NavigableMap navigableMap0, Object object0) {
        super(navigableMap0, object0);
    }

    @Override
    public Map.Entry ceilingEntry(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().ceilingEntry(object0), this.mutex);
    }

    @Override
    public Object ceilingKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().ceilingKey(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public Map delegate() {
        return this.delegate();
    }

    public NavigableMap delegate() {
        return (NavigableMap)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public SortedMap delegate() {
        return this.delegate();
    }

    @Override
    public NavigableSet descendingKeySet() {
        NavigableSet navigableSet1;
        NavigableSet navigableSet0;
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            navigableSet0 = this.descendingKeySet;
            if(navigableSet0 == null) {
                navigableSet1 = new Synchronized.SynchronizedNavigableSet(this.delegate().descendingKeySet(), this.mutex);
                this.descendingKeySet = navigableSet1;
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
    public NavigableMap descendingMap() {
        NavigableMap navigableMap1;
        NavigableMap navigableMap0;
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            navigableMap0 = this.descendingMap;
            if(navigableMap0 == null) {
                navigableMap1 = new Synchronized.SynchronizedNavigableMap(this.delegate().descendingMap(), this.mutex);
                this.descendingMap = navigableMap1;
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
        return navigableMap1;
    label_12:
        __monitor_exit(object0);
        return navigableMap0;
    }

    @Override
    public Map.Entry firstEntry() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().firstEntry(), this.mutex);
    }

    @Override
    public Map.Entry floorEntry(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().floorEntry(object0), this.mutex);
    }

    @Override
    public Object floorKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().floorKey(object0);
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableMap(this.delegate().headMap(object0, z), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public SortedMap headMap(Object object0) {
        return this.headMap(object0, false);
    }

    @Override
    public Map.Entry higherEntry(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().higherEntry(object0), this.mutex);
    }

    @Override
    public Object higherKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().higherKey(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMap
    public Set keySet() {
        return this.navigableKeySet();
    }

    @Override
    public Map.Entry lastEntry() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().lastEntry(), this.mutex);
    }

    @Override
    public Map.Entry lowerEntry(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().lowerEntry(object0), this.mutex);
    }

    @Override
    public Object lowerKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().lowerKey(object0);
    }

    @Override
    public NavigableSet navigableKeySet() {
        NavigableSet navigableSet1;
        NavigableSet navigableSet0;
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            navigableSet0 = this.navigableKeySet;
            if(navigableSet0 == null) {
                navigableSet1 = new Synchronized.SynchronizedNavigableSet(this.delegate().navigableKeySet(), this.mutex);
                this.navigableKeySet = navigableSet1;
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
    public Map.Entry pollFirstEntry() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().pollFirstEntry(), this.mutex);
    }

    @Override
    public Map.Entry pollLastEntry() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return V6.d(this.delegate().pollLastEntry(), this.mutex);
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableMap(this.delegate().subMap(object0, z, object1, z1), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public SortedMap subMap(Object object0, Object object1) {
        return this.subMap(object0, true, object1, false);
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedNavigableMap(this.delegate().tailMap(object0, z), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSortedMap
    public SortedMap tailMap(Object object0) {
        return this.tailMap(object0, true);
    }
}

