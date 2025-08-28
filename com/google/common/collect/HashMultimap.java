package com.google.common.collect;

import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public final class HashMultimap extends HashMultimapGwtSerializationDependencies {
    private static final int DEFAULT_VALUES_PER_KEY = 2;
    transient int expectedValuesPerKey;
    private static final long serialVersionUID;

    private HashMultimap() {
        this(12, 2);
    }

    private HashMultimap(int v, int v1) {
        super(CompactHashMap.createWithExpectedSize(v));
        this.expectedValuesPerKey = 2;
        j0.checkArgument(v1 >= 0);
        this.expectedValuesPerKey = v1;
    }

    private HashMultimap(U4 u40) {
        super(CompactHashMap.createWithExpectedSize(u40.keySet().size()));
        this.expectedValuesPerKey = 2;
        this.putAll(u40);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean containsEntry(Object object0, Object object1) {
        return super.containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public boolean containsKey(Object object0) {
        return super.containsKey(object0);
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static HashMultimap create() {
        return new HashMultimap();
    }

    public static HashMultimap create(int v, int v1) {
        return new HashMultimap(v, v1);
    }

    public static HashMultimap create(U4 u40) {
        return new HashMultimap(u40);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set createCollection() {
        return CompactHashSet.createWithExpectedSize(this.expectedValuesPerKey);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set entries() {
        return super.entries();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set get(Object object0) {
        return super.get(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U4
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public Set keySet() {
        return super.keySet();
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public j5 keys() {
        return super.keys();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public boolean put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean putAll(U4 u40) {
        return super.putAll(u40);
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean putAll(Object object0, Iterable iterable0) {
        return super.putAll(object0, iterable0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.expectedValuesPerKey = 2;
        int v = objectInputStream0.readInt();
        this.setMap(CompactHashMap.createWithExpectedSize(12));
        V6.q(this, objectInputStream0, v);
    }

    @Override  // com.google.common.collect.U5, com.google.common.collect.H
    public boolean remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set removeAll(Object object0) {
        return super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set replaceValues(Object object0, Iterable iterable0) {
        return super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public int size() {
        return super.size();
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection values() {
        return super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        V6.z(this, objectOutputStream0);
    }
}

