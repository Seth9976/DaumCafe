package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class f5 extends H {
    public final U4 b;
    public final p4 c;

    public f5(U4 u40, p4 p40) {
        super();
        this.b = (U4)j0.checkNotNull(u40);
        this.c = (p4)j0.checkNotNull(p40);
    }

    public Collection a(Object object0, Collection collection0) {
        j0.checkNotNull(this.c);
        Y3 y30 = new Y3(this.c, object0);
        return collection0 instanceof List ? p3.transform(((List)collection0), y30) : n0.transform(collection0, y30);
    }

    @Override  // com.google.common.collect.H
    public void clear() {
        this.b.clear();
    }

    @Override  // com.google.common.collect.H
    public boolean containsKey(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // com.google.common.collect.H
    public final Map createAsMap() {
        return T4.transformEntries(this.b.asMap(), new e5(this));
    }

    @Override  // com.google.common.collect.H
    public final Collection createEntries() {
        return new E(this);
    }

    @Override  // com.google.common.collect.H
    public final Set createKeySet() {
        return this.b.keySet();
    }

    @Override  // com.google.common.collect.H
    public final j5 createKeys() {
        return this.b.keys();
    }

    @Override  // com.google.common.collect.H
    public final Collection createValues() {
        Collection collection0 = this.b.entries();
        j0.checkNotNull(this.c);
        return n0.transform(collection0, new Z3(this.c));
    }

    @Override  // com.google.common.collect.H
    public final Iterator entryIterator() {
        Iterator iterator0 = this.b.entries().iterator();
        j0.checkNotNull(this.c);
        return S2.transform(iterator0, new b4(this.c));
    }

    @Override  // com.google.common.collect.H
    public Collection get(Object object0) {
        return this.a(object0, this.b.get(object0));
    }

    @Override  // com.google.common.collect.H
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override  // com.google.common.collect.H
    public boolean put(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    public boolean putAll(U4 u40) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    public boolean putAll(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    public boolean remove(Object object0, Object object1) {
        return this.get(object0).remove(object1);
    }

    @Override  // com.google.common.collect.H
    public Collection removeAll(Object object0) {
        return this.a(object0, this.b.removeAll(object0));
    }

    @Override  // com.google.common.collect.H
    public Collection replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    public int size() {
        return this.b.size();
    }
}

