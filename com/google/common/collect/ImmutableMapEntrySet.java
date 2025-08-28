package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map.Entry;

abstract class ImmutableMapEntrySet extends ImmutableSet {
    static class EntrySetSerializedForm implements Serializable {
        final ImmutableMap map;
        private static final long serialVersionUID;

        public EntrySetSerializedForm(ImmutableMap immutableMap0) {
            super();
            this.map = immutableMap0;
        }

        public Object readResolve() {
            return this.map.entrySet();
        }
    }

    static final class RegularEntrySet extends ImmutableMapEntrySet {
        private final transient ImmutableList entries;
        private final transient ImmutableMap map;

        public RegularEntrySet(ImmutableMap immutableMap0, ImmutableList immutableList0) {
            super();
            this.map = immutableMap0;
            this.entries = immutableList0;
        }

        public RegularEntrySet(ImmutableMap immutableMap0, Map.Entry[] arr_map$Entry) {
            this(immutableMap0, ImmutableList.asImmutableList(arr_map$Entry));
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] arr_object, int v) {
            return this.entries.copyIntoArray(arr_object, v);
        }

        @Override  // com.google.common.collect.ImmutableSet
        public ImmutableList createAsList() {
            return this.entries;
        }

        @Override  // com.google.common.collect.ImmutableSet
        public x7 iterator() {
            return this.entries.iterator();
        }

        @Override  // com.google.common.collect.ImmutableSet
        public Iterator iterator() {
            return this.iterator();
        }

        @Override  // com.google.common.collect.ImmutableMapEntrySet
        public ImmutableMap map() {
            return this.map;
        }
    }

    public ImmutableMapEntrySet() {
        super();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = this.map().get(((Map.Entry)object0).getKey());
            return object1 != null && object1.equals(((Map.Entry)object0).getValue());
        }
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public int hashCode() {
        return this.map().hashCode();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return this.map().isHashCodeFast();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.map().isPartialView();
    }

    public abstract ImmutableMap map();

    @Override
    public int size() {
        return this.map().size();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Object writeReplace() {
        return new EntrySetSerializedForm(this.map());
    }
}

