package com.google.common.collect;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ArrayListMultimap extends ArrayListMultimapGwtSerializationDependencies {
    private static final int DEFAULT_VALUES_PER_KEY = 3;
    transient int expectedValuesPerKey;
    private static final long serialVersionUID;

    private ArrayListMultimap() {
        this(12, 3);
    }

    private ArrayListMultimap(int v, int v1) {
        super(CompactHashMap.createWithExpectedSize(v));
        V6.f(v1, "expectedValuesPerKey");
        this.expectedValuesPerKey = v1;
    }

    private ArrayListMultimap(U4 u40) {
        this(u40.keySet().size(), (u40 instanceof ArrayListMultimap ? ((ArrayListMultimap)u40).expectedValuesPerKey : 3));
        this.putAll(u40);
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean containsEntry(Object object0, Object object1) {
        return super.containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public boolean containsKey(Object object0) {
        return super.containsKey(object0);
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static ArrayListMultimap create() {
        return new ArrayListMultimap();
    }

    public static ArrayListMultimap create(int v, int v1) {
        return new ArrayListMultimap(v, v1);
    }

    public static ArrayListMultimap create(U4 u40) {
        return new ArrayListMultimap(u40);
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public List createCollection() {
        return new ArrayList(this.expectedValuesPerKey);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public Collection entries() {
        return super.entries();
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public List get(Object object0) {
        return super.get(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U4
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public Set keySet() {
        return super.keySet();
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public j5 keys() {
        return super.keys();
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public boolean put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean putAll(U4 u40) {
        return super.putAll(u40);
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean putAll(Object object0, Iterable iterable0) {
        return super.putAll(object0, iterable0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.expectedValuesPerKey = 3;
        int v = objectInputStream0.readInt();
        this.setMap(CompactHashMap.create());
        V6.q(this, objectInputStream0, v);
    }

    @Override  // com.google.common.collect.h3, com.google.common.collect.H
    public boolean remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public List removeAll(Object object0) {
        return super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractListMultimap
    public List replaceValues(Object object0, Iterable iterable0) {
        return super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public int size() {
        return super.size();
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    @Deprecated
    public void trimToSize() {
        for(Object object0: this.backingMap().values()) {
            ((ArrayList)(((Collection)object0))).trimToSize();
        }
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.h3
    public Collection values() {
        return super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        V6.z(this, objectOutputStream0);
    }
}

