package com.google.common.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public abstract class ImmutableMultiset extends ImmutableMultisetGwtSerializationDependencies implements j5 {
    final class EntrySet extends IndexedImmutableSet {
        private static final long serialVersionUID;

        private EntrySet(ImmutableMultiset immutableMultiset0) {
            ImmutableMultiset.this = immutableMultiset0;
            super();
        }

        public EntrySet(ImmutableMultiset immutableMultiset0, d2 d20) {
            this(immutableMultiset0);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(!(object0 instanceof i5) || ((i5)object0).getCount() <= 0) {
                return false;
            }
            Object object1 = ((i5)object0).getElement();
            return ImmutableMultiset.this.count(object1) == ((i5)object0).getCount();
        }

        public i5 get(int v) {
            return ImmutableMultiset.this.getEntry(v);
        }

        @Override  // com.google.common.collect.IndexedImmutableSet
        public Object get(int v) {
            return this.get(v);
        }

        @Override  // com.google.common.collect.ImmutableSet
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override  // com.google.common.collect.ImmutableSet
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }
    }

    static class EntrySetSerializedForm implements Serializable {
        final ImmutableMultiset multiset;

        public EntrySetSerializedForm(ImmutableMultiset immutableMultiset0) {
            super();
            this.multiset = immutableMultiset0;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    private transient ImmutableList asList;
    private transient ImmutableSet entrySet;

    public ImmutableMultiset() {
        super();
    }

    @Override  // com.google.common.collect.j5
    @Deprecated
    public final int add(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        ImmutableList immutableList0 = this.asList;
        if(immutableList0 == null) {
            immutableList0 = super.asList();
            this.asList = immutableList0;
        }
        return immutableList0;
    }

    public static e2 builder() {
        return new e2();
    }

    @Override  // com.google.common.collect.j5, com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.count(object0) > 0;
    }

    private static ImmutableMultiset copyFromElements(Object[] arr_object) {
        return new e2().add(arr_object).build();
    }

    public static ImmutableMultiset copyFromEntries(Collection collection0) {
        e2 e20 = new e2(collection0.size());
        for(Object object0: collection0) {
            e20.addCopies(((i5)object0).getElement(), ((i5)object0).getCount());
        }
        return e20.build();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        for(Object object0: this.entrySet()) {
            Arrays.fill(arr_object, v, ((i5)object0).getCount() + v, ((i5)object0).getElement());
            v += ((i5)object0).getCount();
        }
        return v;
    }

    public static ImmutableMultiset copyOf(Iterable iterable0) {
        if(iterable0 instanceof ImmutableMultiset && !((ImmutableMultiset)iterable0).isPartialView()) {
            return (ImmutableMultiset)iterable0;
        }
        e2 e20 = new e2((iterable0 instanceof j5 ? ((j5)iterable0).elementSet().size() : 11));
        e20.addAll(iterable0);
        return e20.build();
    }

    public static ImmutableMultiset copyOf(Iterator iterator0) {
        return new e2().addAll(iterator0).build();
    }

    public static ImmutableMultiset copyOf(Object[] arr_object) {
        return ImmutableMultiset.copyFromElements(arr_object);
    }

    @Override  // com.google.common.collect.j5
    public abstract int count(Object arg1);

    private ImmutableSet createEntrySet() {
        return this.isEmpty() ? ImmutableSet.of() : new EntrySet(this, null);
    }

    public abstract ImmutableSet elementSet();

    @Override  // com.google.common.collect.j5
    public Set elementSet() {
        return this.elementSet();
    }

    public ImmutableSet entrySet() {
        ImmutableSet immutableSet0 = this.entrySet;
        if(immutableSet0 == null) {
            immutableSet0 = this.createEntrySet();
            this.entrySet = immutableSet0;
        }
        return immutableSet0;
    }

    @Override  // com.google.common.collect.j5
    public Set entrySet() {
        return this.entrySet();
    }

    @Override  // com.google.common.collect.j5
    public boolean equals(Object object0) {
        return y5.b(this, object0);
    }

    public abstract i5 getEntry(int arg1);

    @Override  // com.google.common.collect.j5
    public int hashCode() {
        return m6.b(this.entrySet());
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public x7 iterator() {
        return new d2(this.entrySet().iterator());
    }

    @Override  // com.google.common.collect.j5, com.google.common.collect.ImmutableCollection
    public Iterator iterator() {
        return this.iterator();
    }

    public static ImmutableMultiset of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static ImmutableMultiset of(Object object0) {
        return ImmutableMultiset.copyFromElements(new Object[]{object0});
    }

    public static ImmutableMultiset of(Object object0, Object object1) {
        return ImmutableMultiset.copyFromElements(new Object[]{object0, object1});
    }

    public static ImmutableMultiset of(Object object0, Object object1, Object object2) {
        return ImmutableMultiset.copyFromElements(new Object[]{object0, object1, object2});
    }

    public static ImmutableMultiset of(Object object0, Object object1, Object object2, Object object3) {
        return ImmutableMultiset.copyFromElements(new Object[]{object0, object1, object2, object3});
    }

    public static ImmutableMultiset of(Object object0, Object object1, Object object2, Object object3, Object object4) {
        return ImmutableMultiset.copyFromElements(new Object[]{object0, object1, object2, object3, object4});
    }

    public static ImmutableMultiset of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object[] arr_object) {
        return new e2().add(object0).add(object1).add(object2).add(object3).add(object4).add(object5).add(arr_object).build();
    }

    @Override  // com.google.common.collect.j5
    @Deprecated
    public final int remove(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.j5
    @Deprecated
    public final int setCount(Object object0, int v) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.j5
    @Deprecated
    public final boolean setCount(Object object0, int v, int v1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.j5
    public String toString() {
        return this.entrySet().toString();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();
}

