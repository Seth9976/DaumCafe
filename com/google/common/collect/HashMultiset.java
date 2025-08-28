package com.google.common.collect;

import java.util.Set;

public final class HashMultiset extends AbstractMapBasedMultiset {
    private static final long serialVersionUID;

    public HashMultiset(int v) {
        super(v);
    }

    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return super.contains(object0);
    }

    public static HashMultiset create() {
        return HashMultiset.create(3);
    }

    public static HashMultiset create(int v) {
        return new HashMultiset(v);
    }

    public static HashMultiset create(Iterable iterable0) {
        HashMultiset hashMultiset0 = HashMultiset.create((iterable0 instanceof j5 ? ((j5)iterable0).elementSet().size() : 11));
        D2.addAll(hashMultiset0, iterable0);
        return hashMultiset0;
    }

    @Override  // com.google.common.collect.K
    public Set elementSet() {
        return super.elementSet();
    }

    @Override  // com.google.common.collect.K
    public Set entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultiset
    public D5 newBackingMap(int v) {
        return new D5(v, 0);
    }
}

