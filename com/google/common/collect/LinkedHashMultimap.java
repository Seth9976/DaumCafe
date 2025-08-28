package com.google.common.collect;

import com.google.common.base.d0;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class LinkedHashMultimap extends LinkedHashMultimapGwtSerializationDependencies {
    static final class ValueEntry extends ImmutableEntry implements W2 {
        ValueEntry nextInValueBucket;
        ValueEntry predecessorInMultimap;
        W2 predecessorInValueSet;
        final int smearedValueHash;
        ValueEntry successorInMultimap;
        W2 successorInValueSet;

        public ValueEntry(Object object0, Object object1, int v, ValueEntry linkedHashMultimap$ValueEntry0) {
            super(object0, object1);
            this.smearedValueHash = v;
            this.nextInValueBucket = linkedHashMultimap$ValueEntry0;
        }

        public ValueEntry getPredecessorInMultimap() {
            ValueEntry linkedHashMultimap$ValueEntry0 = this.predecessorInMultimap;
            Objects.requireNonNull(linkedHashMultimap$ValueEntry0);
            return linkedHashMultimap$ValueEntry0;
        }

        @Override  // com.google.common.collect.W2
        public W2 getPredecessorInValueSet() {
            W2 w20 = this.predecessorInValueSet;
            Objects.requireNonNull(w20);
            return w20;
        }

        public ValueEntry getSuccessorInMultimap() {
            ValueEntry linkedHashMultimap$ValueEntry0 = this.successorInMultimap;
            Objects.requireNonNull(linkedHashMultimap$ValueEntry0);
            return linkedHashMultimap$ValueEntry0;
        }

        @Override  // com.google.common.collect.W2
        public W2 getSuccessorInValueSet() {
            W2 w20 = this.successorInValueSet;
            Objects.requireNonNull(w20);
            return w20;
        }

        public boolean matchesValue(Object object0, int v) {
            return this.smearedValueHash == v && d0.equal(this.getValue(), object0);
        }

        public static ValueEntry newHeader() {
            return new ValueEntry(null, null, 0, null);
        }

        public void setPredecessorInMultimap(ValueEntry linkedHashMultimap$ValueEntry0) {
            this.predecessorInMultimap = linkedHashMultimap$ValueEntry0;
        }

        @Override  // com.google.common.collect.W2
        public void setPredecessorInValueSet(W2 w20) {
            this.predecessorInValueSet = w20;
        }

        public void setSuccessorInMultimap(ValueEntry linkedHashMultimap$ValueEntry0) {
            this.successorInMultimap = linkedHashMultimap$ValueEntry0;
        }

        @Override  // com.google.common.collect.W2
        public void setSuccessorInValueSet(W2 w20) {
            this.successorInValueSet = w20;
        }
    }

    private static final int DEFAULT_KEY_CAPACITY = 16;
    private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
    static final double VALUE_SET_LOAD_FACTOR = 1.0;
    private transient ValueEntry multimapHeaderEntry;
    private static final long serialVersionUID = 1L;
    transient int valueSetCapacity;

    private LinkedHashMultimap(int v, int v1) {
        super(CompactLinkedHashMap.createWithExpectedSize(v));
        this.valueSetCapacity = 2;
        V6.f(v1, "expectedValuesPerKey");
        this.valueSetCapacity = v1;
        ValueEntry linkedHashMultimap$ValueEntry0 = ValueEntry.newHeader();
        this.multimapHeaderEntry = linkedHashMultimap$ValueEntry0;
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap$ValueEntry0, linkedHashMultimap$ValueEntry0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Map asMap() {
        return super.asMap();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public void clear() {
        super.clear();
        LinkedHashMultimap.succeedsInMultimap(this.multimapHeaderEntry, this.multimapHeaderEntry);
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

    public static LinkedHashMultimap create() {
        return new LinkedHashMultimap(16, 2);
    }

    public static LinkedHashMultimap create(int v, int v1) {
        return new LinkedHashMultimap(T4.c(v), T4.c(v1));
    }

    public static LinkedHashMultimap create(U4 u40) {
        LinkedHashMultimap linkedHashMultimap0 = LinkedHashMultimap.create(u40.keySet().size(), 2);
        linkedHashMultimap0.putAll(u40);
        return linkedHashMultimap0;
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection createCollection() {
        return this.createCollection();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Collection createCollection(Object object0) {
        return new V2(this, object0, this.valueSetCapacity);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set createCollection() {
        return CompactLinkedHashSet.createWithExpectedSize(this.valueSetCapacity);
    }

    private static void deleteFromMultimap(ValueEntry linkedHashMultimap$ValueEntry0) {
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap$ValueEntry0.getPredecessorInMultimap(), linkedHashMultimap$ValueEntry0.getSuccessorInMultimap());
    }

    private static void deleteFromValueSet(W2 w20) {
        LinkedHashMultimap.succeedsInValueSet(w20.getPredecessorInValueSet(), w20.getSuccessorInValueSet());
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set entries() {
        return super.entries();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Iterator entryIterator() {
        return new T2(this);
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
        ValueEntry linkedHashMultimap$ValueEntry0 = ValueEntry.newHeader();
        this.multimapHeaderEntry = linkedHashMultimap$ValueEntry0;
        LinkedHashMultimap.succeedsInMultimap(linkedHashMultimap$ValueEntry0, linkedHashMultimap$ValueEntry0);
        this.valueSetCapacity = 2;
        int v = objectInputStream0.readInt();
        CompactLinkedHashMap compactLinkedHashMap0 = CompactLinkedHashMap.createWithExpectedSize(12);
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = objectInputStream0.readObject();
            compactLinkedHashMap0.put(object0, this.createCollection(object0));
        }
        int v3 = objectInputStream0.readInt();
        for(int v1 = 0; v1 < v3; ++v1) {
            Object object1 = objectInputStream0.readObject();
            Object object2 = objectInputStream0.readObject();
            Collection collection0 = (Collection)compactLinkedHashMap0.get(object1);
            Objects.requireNonNull(collection0);
            collection0.add(object2);
        }
        this.setMap(compactLinkedHashMap0);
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
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractSetMultimap
    public Set replaceValues(Object object0, Iterable iterable0) {
        return super.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public int size() {
        return super.size();
    }

    private static void succeedsInMultimap(ValueEntry linkedHashMultimap$ValueEntry0, ValueEntry linkedHashMultimap$ValueEntry1) {
        linkedHashMultimap$ValueEntry0.setSuccessorInMultimap(linkedHashMultimap$ValueEntry1);
        linkedHashMultimap$ValueEntry1.setPredecessorInMultimap(linkedHashMultimap$ValueEntry0);
    }

    private static void succeedsInValueSet(W2 w20, W2 w21) {
        w20.setSuccessorInValueSet(w21);
        w21.setPredecessorInValueSet(w20);
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap
    public Iterator valueIterator() {
        return new S(this.entryIterator(), 1);
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.U5
    public Collection values() {
        return super.values();
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeInt(this.keySet().size());
        for(Object object0: this.keySet()) {
            objectOutputStream0.writeObject(object0);
        }
        objectOutputStream0.writeInt(this.size());
        for(Object object1: this.entries()) {
            objectOutputStream0.writeObject(((Map.Entry)object1).getKey());
            objectOutputStream0.writeObject(((Map.Entry)object1).getValue());
        }
    }
}

