package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

class Multimaps.CustomSortedSetMultimap extends AbstractSortedSetMultimap {
    transient E0 factory;
    private static final long serialVersionUID;
    transient Comparator valueComparator;

    public Multimaps.CustomSortedSetMultimap(Map map0, E0 e00) {
        super(map0);
        this.factory = (E0)j0.checkNotNull(e00);
        this.valueComparator = ((SortedSet)e00.get()).comparator();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Map createAsMap() {
        return this.createMaybeNavigableAsMap();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Set createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public SortedSet createCollection() {
        return (SortedSet)this.factory.get();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Set createKeySet() {
        return this.createMaybeNavigableKeySet();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        E0 e00 = (E0)objectInputStream0.readObject();
        this.factory = e00;
        this.valueComparator = ((SortedSet)e00.get()).comparator();
        this.setMap(((Map)objectInputStream0.readObject()));
    }

    @Override  // com.google.common.collect.AbstractSortedSetMultimap
    public Comparator valueComparator() {
        return this.valueComparator;
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.factory);
        objectOutputStream0.writeObject(this.backingMap());
    }
}

