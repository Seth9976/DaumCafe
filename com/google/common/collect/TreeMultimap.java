package com.google.common.collect;

import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

public class TreeMultimap extends AbstractSortedKeySortedSetMultimap {
    private transient Comparator keyComparator;
    private static final long serialVersionUID;
    private transient Comparator valueComparator;

    public TreeMultimap(Comparator comparator0, Comparator comparator1) {
        super(new TreeMap(comparator0));
        this.keyComparator = comparator0;
        this.valueComparator = comparator1;
    }

    private TreeMultimap(Comparator comparator0, Comparator comparator1, U4 u40) {
        this(comparator0, comparator1);
        this.putAll(u40);
    }

    @Override  // com.google.common.collect.AbstractSortedKeySortedSetMultimap
    public Map asMap() {
        return this.asMap();
    }

    public NavigableMap asMap() {
        return (NavigableMap)super.asMap();
    }

    @Override  // com.google.common.collect.AbstractSortedKeySortedSetMultimap
    public SortedMap asMap() {
        return this.asMap();
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public void clear() {
        super.clear();
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean containsEntry(Object object0, Object object1) {
        return super.containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public boolean containsKey(Object object0) {
        return super.containsKey(object0);
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean containsValue(Object object0) {
        return super.containsValue(object0);
    }

    public static TreeMultimap create() {
        return new TreeMultimap(H5.natural(), H5.natural());
    }

    public static TreeMultimap create(U4 u40) {
        return new TreeMultimap(H5.natural(), H5.natural(), u40);
    }

    public static TreeMultimap create(Comparator comparator0, Comparator comparator1) {
        return new TreeMultimap(((Comparator)j0.checkNotNull(comparator0)), ((Comparator)j0.checkNotNull(comparator1)));
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Map createAsMap() {
        return this.createMaybeNavigableAsMap();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createCollection(Object object0) {
        if(object0 == null) {
            this.keyComparator().compare(null, null);
        }
        return super.createCollection(object0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Set createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public SortedSet createCollection() {
        return new TreeSet(this.valueComparator);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public Set entries() {
        return super.entries();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.U5
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Collection get(Object object0) {
        return this.get(object0);
    }

    public NavigableSet get(Object object0) {
        return (NavigableSet)super.get(object0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Set get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public SortedSet get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.H, com.google.common.collect.U4
    public int hashCode() {
        return super.hashCode();
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Deprecated
    public Comparator keyComparator() {
        return this.keyComparator;
    }

    public NavigableSet keySet() {
        return (NavigableSet)super.keySet();
    }

    @Override  // com.google.common.collect.AbstractSortedKeySortedSetMultimap
    public Set keySet() {
        return this.keySet();
    }

    @Override  // com.google.common.collect.AbstractSortedKeySortedSetMultimap
    public SortedSet keySet() {
        return this.keySet();
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public j5 keys() {
        return super.keys();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.w6
    public boolean put(Object object0, Object object1) {
        return super.put(object0, object1);
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean putAll(U4 u40) {
        return super.putAll(u40);
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean putAll(Object object0, Iterable iterable0) {
        return super.putAll(object0, iterable0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.keyComparator = (Comparator)j0.checkNotNull(((Comparator)objectInputStream0.readObject()));
        this.valueComparator = (Comparator)j0.checkNotNull(((Comparator)objectInputStream0.readObject()));
        this.setMap(new TreeMap(this.keyComparator));
        V6.q(this, objectInputStream0, objectInputStream0.readInt());
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.U5, com.google.common.collect.H
    public boolean remove(Object object0, Object object1) {
        return super.remove(object0, object1);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public SortedSet removeAll(Object object0) {
        return super.removeAll(object0);
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public SortedSet replaceValues(Object object0, Iterable iterable0) {
        return super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.w6, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public int size() {
        return super.size();
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.AbstractSortedKeySortedSetMultimap
    public Comparator valueComparator() {
        return this.valueComparator;
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Collection values() {
        return super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.keyComparator());
        objectOutputStream0.writeObject(this.valueComparator());
        V6.z(this, objectOutputStream0);
    }
}

