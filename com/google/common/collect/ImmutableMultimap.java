package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public abstract class ImmutableMultimap extends e0 implements Serializable {
    static class EntryCollection extends ImmutableCollection {
        final ImmutableMultimap multimap;
        private static final long serialVersionUID;

        public EntryCollection(ImmutableMultimap immutableMultimap0) {
            super();
            this.multimap = immutableMultimap0;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(object0 instanceof Map.Entry) {
                Object object1 = ((Map.Entry)object0).getKey();
                Object object2 = ((Map.Entry)object0).getValue();
                return this.multimap.containsEntry(object1, object2);
            }
            return false;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return this.multimap.isPartialView();
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public x7 iterator() {
            return this.multimap.entryIterator();
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            return this.multimap.size();
        }
    }

    class Keys extends ImmutableMultiset {
        public Keys(ImmutableMultimap immutableMultimap0) {
            ImmutableMultimap.this = immutableMultimap0;
            super();
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public boolean contains(Object object0) {
            return ImmutableMultimap.this.containsKey(object0);
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public int count(Object object0) {
            Collection collection0 = (Collection)ImmutableMultimap.this.map.get(object0);
            return collection0 == null ? 0 : collection0.size();
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public ImmutableSet elementSet() {
            return ImmutableMultimap.this.keySet();
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public Set elementSet() {
            return this.elementSet();
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public i5 getEntry(int v) {
            Map.Entry map$Entry0 = (Map.Entry)ImmutableMultimap.this.map.entrySet().asList().get(v);
            return y5.immutableEntry(map$Entry0.getKey(), ((Collection)map$Entry0.getValue()).size());
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.j5
        public int size() {
            return ImmutableMultimap.this.size();
        }

        @Override  // com.google.common.collect.ImmutableMultiset
        public Object writeReplace() {
            return new KeysSerializedForm(ImmutableMultimap.this);
        }
    }

    static final class KeysSerializedForm implements Serializable {
        final ImmutableMultimap multimap;

        public KeysSerializedForm(ImmutableMultimap immutableMultimap0) {
            super();
            this.multimap = immutableMultimap0;
        }

        public Object readResolve() {
            return this.multimap.keys();
        }
    }

    static final class Values extends ImmutableCollection {
        private final transient ImmutableMultimap multimap;
        private static final long serialVersionUID;

        public Values(ImmutableMultimap immutableMultimap0) {
            super();
            this.multimap = immutableMultimap0;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            return this.multimap.containsValue(object0);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] arr_object, int v) {
            for(Object object0: this.multimap.map.values()) {
                v = ((ImmutableCollection)object0).copyIntoArray(arr_object, v);
            }
            return v;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public x7 iterator() {
            return this.multimap.valueIterator();
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            return this.multimap.size();
        }
    }

    final transient ImmutableMap map;
    private static final long serialVersionUID;
    final transient int size;

    public ImmutableMultimap(ImmutableMap immutableMap0, int v) {
        super();
        this.map = immutableMap0;
        this.size = v;
    }

    public ImmutableMap asMap() {
        return this.map;
    }

    @Override  // com.google.common.collect.H
    public Map asMap() {
        return this.asMap();
    }

    public static b2 builder() {
        return new b2();
    }

    @Override  // com.google.common.collect.e0
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    public boolean containsEntry(Object object0, Object object1) {
        return super.containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.e0
    public boolean containsKey(Object object0) {
        return this.map.containsKey(object0);
    }

    @Override  // com.google.common.collect.H
    public boolean containsValue(Object object0) {
        return object0 != null && super.containsValue(object0);
    }

    public static ImmutableMultimap copyOf(U4 u40) {
        return u40 instanceof ImmutableMultimap && !((ImmutableMultimap)u40).isPartialView() ? ((ImmutableMultimap)u40) : ImmutableListMultimap.copyOf(u40);
    }

    public static ImmutableMultimap copyOf(Iterable iterable0) {
        return ImmutableListMultimap.copyOf(iterable0);
    }

    @Override  // com.google.common.collect.H
    public Map createAsMap() {
        throw new AssertionError("should never be called");
    }

    public ImmutableCollection createEntries() {
        return new EntryCollection(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createEntries() {
        return this.createEntries();
    }

    @Override  // com.google.common.collect.H
    public Set createKeySet() {
        throw new AssertionError("unreachable");
    }

    public ImmutableMultiset createKeys() {
        return new Keys(this);
    }

    @Override  // com.google.common.collect.H
    public j5 createKeys() {
        return this.createKeys();
    }

    public ImmutableCollection createValues() {
        return new Values(this);
    }

    @Override  // com.google.common.collect.H
    public Collection createValues() {
        return this.createValues();
    }

    public ImmutableCollection entries() {
        return (ImmutableCollection)super.entries();
    }

    @Override  // com.google.common.collect.H
    public Collection entries() {
        return this.entries();
    }

    public x7 entryIterator() {
        return new Z1(this);
    }

    @Override  // com.google.common.collect.H
    public Iterator entryIterator() {
        return this.entryIterator();
    }

    @Override  // com.google.common.collect.H
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    public abstract ImmutableCollection get(Object arg1);

    @Override  // com.google.common.collect.e0
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.H
    public int hashCode() {
        return super.hashCode();
    }

    public abstract ImmutableMultimap inverse();

    @Override  // com.google.common.collect.H
    public boolean isEmpty() {
        return super.isEmpty();
    }

    public boolean isPartialView() {
        return this.map.isPartialView();
    }

    public ImmutableSet keySet() {
        return this.map.keySet();
    }

    @Override  // com.google.common.collect.H
    public Set keySet() {
        return this.keySet();
    }

    public ImmutableMultiset keys() {
        return (ImmutableMultiset)super.keys();
    }

    @Override  // com.google.common.collect.H
    public j5 keys() {
        return this.keys();
    }

    public static ImmutableMultimap of() {
        return ImmutableListMultimap.of();
    }

    public static ImmutableMultimap of(Object object0, Object object1) {
        return ImmutableListMultimap.of(object0, object1);
    }

    public static ImmutableMultimap of(Object object0, Object object1, Object object2, Object object3) {
        return ImmutableListMultimap.of(object0, object1, object2, object3);
    }

    public static ImmutableMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        return ImmutableListMultimap.of(object0, object1, object2, object3, object4, object5);
    }

    public static ImmutableMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        return ImmutableListMultimap.of(object0, object1, object2, object3, object4, object5, object6, object7);
    }

    public static ImmutableMultimap of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        return ImmutableListMultimap.of(object0, object1, object2, object3, object4, object5, object6, object7, object8, object9);
    }

    @Override  // com.google.common.collect.H
    @Deprecated
    public final boolean put(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    @Deprecated
    public final boolean putAll(U4 u40) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    @Deprecated
    public final boolean putAll(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    @Deprecated
    public final boolean remove(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public ImmutableCollection removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.e0
    @Deprecated
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Deprecated
    public ImmutableCollection replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.H
    @Deprecated
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.e0
    public int size() {
        return this.size;
    }

    @Override  // com.google.common.collect.H
    public String toString() {
        return super.toString();
    }

    public x7 valueIterator() {
        return new a2(this);
    }

    @Override  // com.google.common.collect.H
    public Iterator valueIterator() {
        return this.valueIterator();
    }

    public ImmutableCollection values() {
        return (ImmutableCollection)super.values();
    }

    @Override  // com.google.common.collect.H
    public Collection values() {
        return this.values();
    }
}

