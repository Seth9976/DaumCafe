package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

abstract class AbstractListMultimap extends AbstractMapBasedMultimap implements h3 {
    private static final long serialVersionUID = 0x5B6E85FC5D362EA5L;

    public AbstractListMultimap(Map map0) {
        super(map0);
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    public abstract List createCollection();

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createUnmodifiableEmptyCollection() {
        return this.createUnmodifiableEmptyCollection();
    }

    public List createUnmodifiableEmptyCollection() {
        return Collections.emptyList();
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        return (List)super.get(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public boolean put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    public List removeAll(Object object0) {
        return (List)super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    public List replaceValues(Object object0, Iterable iterable0) {
        return (List)super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection unmodifiableCollectionSubclass(Collection collection0) {
        return Collections.unmodifiableList(((List)collection0));
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection wrapCollection(Object object0, Collection collection0) {
        return this.wrapList(object0, ((List)collection0), null);
    }
}

