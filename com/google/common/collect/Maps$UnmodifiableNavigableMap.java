package com.google.common.collect;

import java.io.Serializable;
import java.util.Collections;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

class Maps.UnmodifiableNavigableMap extends z1 implements Serializable, NavigableMap {
    private final NavigableMap delegate;
    private transient Maps.UnmodifiableNavigableMap descendingMap;

    public Maps.UnmodifiableNavigableMap(NavigableMap navigableMap0) {
        super();
        this.delegate = navigableMap0;
    }

    public Maps.UnmodifiableNavigableMap(NavigableMap navigableMap0, Maps.UnmodifiableNavigableMap maps$UnmodifiableNavigableMap0) {
        super();
        this.delegate = navigableMap0;
        this.descendingMap = maps$UnmodifiableNavigableMap0;
    }

    @Override
    public Map.Entry ceilingEntry(Object object0) {
        return T4.b(this.delegate.ceilingEntry(object0));
    }

    @Override
    public Object ceilingKey(Object object0) {
        return this.delegate.ceilingKey(object0);
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.r1
    public Map delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.z1
    public SortedMap delegate() {
        return Collections.unmodifiableSortedMap(this.delegate);
    }

    @Override
    public NavigableSet descendingKeySet() {
        return m6.unmodifiableNavigableSet(this.delegate.descendingKeySet());
    }

    @Override
    public NavigableMap descendingMap() {
        Maps.UnmodifiableNavigableMap maps$UnmodifiableNavigableMap0 = this.descendingMap;
        if(maps$UnmodifiableNavigableMap0 == null) {
            maps$UnmodifiableNavigableMap0 = new Maps.UnmodifiableNavigableMap(this.delegate.descendingMap(), this);
            this.descendingMap = maps$UnmodifiableNavigableMap0;
        }
        return maps$UnmodifiableNavigableMap0;
    }

    @Override
    public Map.Entry firstEntry() {
        return T4.b(this.delegate.firstEntry());
    }

    @Override
    public Map.Entry floorEntry(Object object0) {
        return T4.b(this.delegate.floorEntry(object0));
    }

    @Override
    public Object floorKey(Object object0) {
        return this.delegate.floorKey(object0);
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        return T4.unmodifiableNavigableMap(this.delegate.headMap(object0, z));
    }

    @Override  // com.google.common.collect.z1
    public SortedMap headMap(Object object0) {
        return this.headMap(object0, false);
    }

    @Override
    public Map.Entry higherEntry(Object object0) {
        return T4.b(this.delegate.higherEntry(object0));
    }

    @Override
    public Object higherKey(Object object0) {
        return this.delegate.higherKey(object0);
    }

    @Override  // com.google.common.collect.r1
    public Set keySet() {
        return this.navigableKeySet();
    }

    @Override
    public Map.Entry lastEntry() {
        return T4.b(this.delegate.lastEntry());
    }

    @Override
    public Map.Entry lowerEntry(Object object0) {
        return T4.b(this.delegate.lowerEntry(object0));
    }

    @Override
    public Object lowerKey(Object object0) {
        return this.delegate.lowerKey(object0);
    }

    @Override
    public NavigableSet navigableKeySet() {
        return m6.unmodifiableNavigableSet(this.delegate.navigableKeySet());
    }

    @Override
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        return T4.unmodifiableNavigableMap(this.delegate.subMap(object0, z, object1, z1));
    }

    @Override  // com.google.common.collect.z1
    public SortedMap subMap(Object object0, Object object1) {
        return this.subMap(object0, true, object1, false);
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        return T4.unmodifiableNavigableMap(this.delegate.tailMap(object0, z));
    }

    @Override  // com.google.common.collect.z1
    public SortedMap tailMap(Object object0) {
        return this.tailMap(object0, true);
    }
}

