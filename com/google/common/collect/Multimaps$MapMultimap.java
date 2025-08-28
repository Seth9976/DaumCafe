package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class Multimaps.MapMultimap extends H implements U5, Serializable {
    final Map map;
    private static final long serialVersionUID = 0x6CDFD44A398C560FL;

    public Multimaps.MapMultimap(Map map0) {
        super();
        this.map = (Map)j0.checkNotNull(map0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public void clear() {
        this.map.clear();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean containsEntry(Object object0, Object object1) {
        return this.map.entrySet().contains(T4.immutableEntry(object0, object1));
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean containsKey(Object object0) {
        return this.map.containsKey(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean containsValue(Object object0) {
        return this.map.containsValue(object0);
    }

    @Override  // com.google.common.collect.H
    public Map createAsMap() {
        return new X4(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createEntries() {
        throw new AssertionError("unreachable");
    }

    @Override  // com.google.common.collect.H
    public Set createKeySet() {
        return this.map.keySet();
    }

    @Override  // com.google.common.collect.H
    public j5 createKeys() {
        return new a5(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createValues() {
        return this.map.values();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.U5
    public Set entries() {
        return this.map.entrySet();
    }

    @Override  // com.google.common.collect.H
    public Iterator entryIterator() {
        return this.map.entrySet().iterator();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set get(Object object0) {
        return new c5(this, object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U4
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean put(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean putAll(U4 u40) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean putAll(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public boolean remove(Object object0, Object object1) {
        return this.map.entrySet().remove(T4.immutableEntry(object0, object1));
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set removeAll(Object object0) {
        Set set0 = new HashSet(2);
        if(!this.map.containsKey(object0)) {
            return set0;
        }
        ((HashSet)set0).add(this.map.remove(object0));
        return set0;
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    public Set replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U5
    public int size() {
        return this.map.size();
    }
}

