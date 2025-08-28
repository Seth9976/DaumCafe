package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public final class p extends s implements NavigableMap {
    public final AbstractMapBasedMultimap i;

    public p(AbstractMapBasedMultimap abstractMapBasedMultimap0, NavigableMap navigableMap0) {
        this.i = abstractMapBasedMultimap0;
        super(abstractMapBasedMultimap0, navigableMap0);
    }

    @Override  // com.google.common.collect.s
    public final SortedSet c() {
        NavigableMap navigableMap0 = this.h();
        return new q(this.i, navigableMap0);
    }

    @Override
    public Map.Entry ceilingEntry(Object object0) {
        Map.Entry map$Entry0 = this.h().ceilingEntry(object0);
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Object ceilingKey(Object object0) {
        return this.h().ceilingKey(object0);
    }

    @Override  // com.google.common.collect.s
    public final Set createKeySet() {
        NavigableMap navigableMap0 = this.h();
        return new q(this.i, navigableMap0);
    }

    @Override  // com.google.common.collect.s
    public final SortedMap d() {
        return this.h();
    }

    @Override
    public NavigableSet descendingKeySet() {
        return this.descendingMap().navigableKeySet();
    }

    @Override
    public NavigableMap descendingMap() {
        NavigableMap navigableMap0 = this.h().descendingMap();
        return new p(this.i, navigableMap0);
    }

    public final Map.Entry e(Iterator iterator0) {
        if(!iterator0.hasNext()) {
            return null;
        }
        Object object0 = iterator0.next();
        Collection collection0 = this.i.createCollection();
        collection0.addAll(((Collection)((Map.Entry)object0).getValue()));
        iterator0.remove();
        return T4.immutableEntry(((Map.Entry)object0).getKey(), this.i.unmodifiableCollectionSubclass(collection0));
    }

    @Override
    public Map.Entry firstEntry() {
        Map.Entry map$Entry0 = this.h().firstEntry();
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Map.Entry floorEntry(Object object0) {
        Map.Entry map$Entry0 = this.h().floorEntry(object0);
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Object floorKey(Object object0) {
        return this.h().floorKey(object0);
    }

    public final NavigableMap h() {
        return (NavigableMap)(((SortedMap)this.e));
    }

    public NavigableMap headMap(Object object0) {
        return this.headMap(object0, false);
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        NavigableMap navigableMap0 = this.h().headMap(object0, z);
        return new p(this.i, navigableMap0);
    }

    @Override  // com.google.common.collect.s
    public SortedMap headMap(Object object0) {
        return this.headMap(object0);
    }

    @Override
    public Map.Entry higherEntry(Object object0) {
        Map.Entry map$Entry0 = this.h().higherEntry(object0);
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Object higherKey(Object object0) {
        return this.h().higherKey(object0);
    }

    public NavigableSet keySet() {
        return (NavigableSet)super.keySet();
    }

    @Override  // com.google.common.collect.s
    public Set keySet() {
        return this.keySet();
    }

    @Override  // com.google.common.collect.s
    public SortedSet keySet() {
        return this.keySet();
    }

    @Override
    public Map.Entry lastEntry() {
        Map.Entry map$Entry0 = this.h().lastEntry();
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Map.Entry lowerEntry(Object object0) {
        Map.Entry map$Entry0 = this.h().lowerEntry(object0);
        return map$Entry0 == null ? null : this.b(map$Entry0);
    }

    @Override
    public Object lowerKey(Object object0) {
        return this.h().lowerKey(object0);
    }

    @Override
    public NavigableSet navigableKeySet() {
        return this.keySet();
    }

    @Override
    public Map.Entry pollFirstEntry() {
        return this.e(this.entrySet().iterator());
    }

    @Override
    public Map.Entry pollLastEntry() {
        return this.e(this.descendingMap().entrySet().iterator());
    }

    public NavigableMap subMap(Object object0, Object object1) {
        return this.subMap(object0, true, object1, false);
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        NavigableMap navigableMap0 = this.h().subMap(object0, z, object1, z1);
        return new p(this.i, navigableMap0);
    }

    @Override  // com.google.common.collect.s
    public SortedMap subMap(Object object0, Object object1) {
        return this.subMap(object0, object1);
    }

    public NavigableMap tailMap(Object object0) {
        return this.tailMap(object0, true);
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        NavigableMap navigableMap0 = this.h().tailMap(object0, z);
        return new p(this.i, navigableMap0);
    }

    @Override  // com.google.common.collect.s
    public SortedMap tailMap(Object object0) {
        return this.tailMap(object0);
    }
}

