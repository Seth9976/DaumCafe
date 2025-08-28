package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map.Entry;

final class ImmutableMapKeySet extends IndexedImmutableSet {
    static class KeySetSerializedForm implements Serializable {
        final ImmutableMap map;
        private static final long serialVersionUID;

        public KeySetSerializedForm(ImmutableMap immutableMap0) {
            super();
            this.map = immutableMap0;
        }

        public Object readResolve() {
            return this.map.keySet();
        }
    }

    private final ImmutableMap map;

    public ImmutableMapKeySet(ImmutableMap immutableMap0) {
        super();
        this.map = immutableMap0;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.map.containsKey(object0);
    }

    @Override  // com.google.common.collect.IndexedImmutableSet
    public Object get(int v) {
        return ((Map.Entry)this.map.entrySet().asList().get(v)).getKey();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override  // com.google.common.collect.IndexedImmutableSet
    public x7 iterator() {
        return this.map.keyIterator();
    }

    @Override  // com.google.common.collect.IndexedImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int size() {
        return this.map.size();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Object writeReplace() {
        return new KeySetSerializedForm(this.map);
    }
}

