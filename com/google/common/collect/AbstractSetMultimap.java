package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

abstract class AbstractSetMultimap extends AbstractMapBasedMultimap implements U5 {
    private static final long serialVersionUID = 0x67226FD4CD0928D8L;

    public AbstractSetMultimap(Map map0) {
        super(map0);
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    public abstract Set createCollection();

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createUnmodifiableEmptyCollection() {
        return this.createUnmodifiableEmptyCollection();
    }

    public Set createUnmodifiableEmptyCollection() {
        return Collections.emptySet();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.U5
    public Set entries() {
        return (Set)super.entries();
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set get(Object object0) {
        return (Set)super.get(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public boolean put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set removeAll(Object object0) {
        return (Set)super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    public Set replaceValues(Object object0, Iterable iterable0) {
        return (Set)super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection unmodifiableCollectionSubclass(Collection collection0) {
        return Collections.unmodifiableSet(((Set)collection0));
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection wrapCollection(Object object0, Collection collection0) {
        return new z(this, object0, ((Set)collection0));
    }
}

