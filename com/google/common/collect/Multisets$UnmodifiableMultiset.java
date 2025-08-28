package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

class Multisets.UnmodifiableMultiset extends u1 implements Serializable {
    final j5 delegate;
    transient Set elementSet;
    transient Set entrySet;
    private static final long serialVersionUID;

    public Multisets.UnmodifiableMultiset(j5 j50) {
        super();
        this.delegate = j50;
    }

    @Override  // com.google.common.collect.u1
    public int add(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1, com.google.common.collect.j5
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1
    public void clear() {
        throw new UnsupportedOperationException();
    }

    public Set createElementSet() {
        return Collections.unmodifiableSet(this.delegate.elementSet());
    }

    @Override  // com.google.common.collect.u1
    public j5 delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.n1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.n1
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.u1
    public Set elementSet() {
        Set set0 = this.elementSet;
        if(set0 == null) {
            set0 = this.createElementSet();
            this.elementSet = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.u1
    public Set entrySet() {
        Set set0 = this.entrySet;
        if(set0 == null) {
            set0 = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.n1, com.google.common.collect.j5
    public Iterator iterator() {
        return S2.unmodifiableIterator(this.delegate.iterator());
    }

    @Override  // com.google.common.collect.u1
    public int remove(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1, com.google.common.collect.j5
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1, com.google.common.collect.j5
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.n1, com.google.common.collect.j5
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.u1
    public int setCount(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.u1
    public boolean setCount(Object object0, int v, int v1) {
        throw new UnsupportedOperationException();
    }
}

