package com.google.common.collect;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

final class EmptyContiguousSet extends ContiguousSet {
    static final class SerializedForm implements Serializable {
        private final J0 domain;
        private static final long serialVersionUID;

        private SerializedForm(J0 j00) {
            super();
            this.domain = j00;
        }

        public SerializedForm(J0 j00, K0 k00) {
            this(j00);
        }

        private Object readResolve() {
            return new EmptyContiguousSet(this.domain);
        }
    }

    public EmptyContiguousSet(J0 j00) {
        super(j00);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList asList() {
        return ImmutableList.of();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return false;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet createDescendingSet() {
        return ImmutableSortedSet.emptySet(H5.natural().reverse());
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 descendingIterator() {
        return O2.e;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator descendingIterator() {
        return this.descendingIterator();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableSet
    public boolean equals(Object object0) {
        return object0 instanceof Set ? ((Set)object0).isEmpty() : false;
    }

    public Comparable first() {
        throw new NoSuchElementException();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object first() {
        return this.first();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public int hashCode() {
        return 0;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet headSetImpl(Comparable comparable0, boolean z) {
        return this;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
        return this.headSetImpl(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public int indexOf(Object object0) {
        return -1;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet intersection(ContiguousSet contiguousSet0) {
        return this;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return true;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 iterator() {
        return O2.e;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator iterator() {
        return this.iterator();
    }

    public Comparable last() {
        throw new NoSuchElementException();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object last() {
        return this.last();
    }

    @Override  // com.google.common.collect.ContiguousSet
    public Range range() {
        throw new NoSuchElementException();
    }

    @Override  // com.google.common.collect.ContiguousSet
    public Range range(BoundType boundType0, BoundType boundType1) {
        throw new NoSuchElementException();
    }

    @Override
    public int size() {
        return 0;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet subSetImpl(Comparable comparable0, boolean z, Comparable comparable1, boolean z1) {
        return this;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSetImpl(((Comparable)object0), z, ((Comparable)object1), z1);
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet tailSetImpl(Comparable comparable0, boolean z) {
        return this;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
        return this.tailSetImpl(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ContiguousSet
    public String toString() {
        return "[]";
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object writeReplace() {
        return new SerializedForm(this.domain, null);
    }
}

