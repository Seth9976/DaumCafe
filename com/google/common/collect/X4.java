package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.base.k0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;

public final class x4 extends M {
    public final NavigableMap b;
    public final k0 c;
    public final v4 d;

    public x4(NavigableMap navigableMap0, k0 k00) {
        super();
        this.b = (NavigableMap)j0.checkNotNull(navigableMap0);
        this.c = k00;
        this.d = new v4(navigableMap0, k00);
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        return S2.filter(this.b.entrySet().iterator(), this.c);
    }

    @Override  // com.google.common.collect.M
    public final Iterator b() {
        return S2.filter(this.b.descendingMap().entrySet().iterator(), this.c);
    }

    @Override  // com.google.common.collect.D4
    public void clear() {
        this.d.clear();
    }

    @Override
    public Comparator comparator() {
        return this.b.comparator();
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.d.containsKey(object0);
    }

    @Override  // com.google.common.collect.M
    public NavigableMap descendingMap() {
        return T4.filterEntries(this.b.descendingMap(), this.c);
    }

    @Override  // com.google.common.collect.D4
    public Set entrySet() {
        return this.d.entrySet();
    }

    @Override  // com.google.common.collect.M
    public Object get(Object object0) {
        return this.d.get(object0);
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        return T4.filterEntries(this.b.headMap(object0, z), this.c);
    }

    @Override
    public boolean isEmpty() {
        return !D2.any(this.b.entrySet(), this.c);
    }

    @Override  // com.google.common.collect.M
    public NavigableSet navigableKeySet() {
        return new w4(this, this);
    }

    @Override  // com.google.common.collect.M
    public Map.Entry pollFirstEntry() {
        return (Map.Entry)D2.a(this.b.entrySet(), this.c);
    }

    @Override  // com.google.common.collect.M
    public Map.Entry pollLastEntry() {
        return (Map.Entry)D2.a(this.b.descendingMap().entrySet(), this.c);
    }

    @Override
    public Object put(Object object0, Object object1) {
        return this.d.put(object0, object1);
    }

    @Override
    public void putAll(Map map0) {
        this.d.putAll(map0);
    }

    @Override
    public Object remove(Object object0) {
        return this.d.remove(object0);
    }

    @Override  // com.google.common.collect.D4
    public int size() {
        return this.d.size();
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        return T4.filterEntries(this.b.subMap(object0, z, object1, z1), this.c);
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        return T4.filterEntries(this.b.tailMap(object0, z), this.c);
    }

    @Override
    public Collection values() {
        return new B4(this, this.b, this.c);
    }
}

