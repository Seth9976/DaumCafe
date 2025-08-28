package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

final class RegularContiguousSet extends ContiguousSet {
    static final class SerializedForm implements Serializable {
        final J0 domain;
        final Range range;

        private SerializedForm(Range range0, J0 j00) {
            super();
            this.range = range0;
            this.domain = j00;
        }

        public SerializedForm(Range range0, J0 j00, O5 o50) {
            this(range0, j00);
        }

        private Object readResolve() {
            return new RegularContiguousSet(this.range, this.domain);
        }
    }

    private final Range range;
    private static final long serialVersionUID;

    public RegularContiguousSet(Range range0, J0 j00) {
        super(j00);
        this.range = range0;
    }

    public static boolean access$000(Comparable comparable0, Comparable comparable1) {
        return RegularContiguousSet.equalsOrThrow(comparable0, comparable1);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        if(object0 == null) {
            return false;
        }
        try {
            return this.range.contains(((Comparable)object0));
        }
        catch(ClassCastException unused_ex) {
            return false;
        }
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return n0.b(this, collection0);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList createAsList() {
        return this.domain.supportsFastOffset ? new ImmutableAsList() {
            {
                RegularContiguousSet.this = regularContiguousSet0;
                super();
            }

            @Override  // com.google.common.collect.ImmutableAsList
            public ImmutableCollection delegateCollection() {
                return this.delegateCollection();
            }

            public ImmutableSortedSet delegateCollection() {
                return RegularContiguousSet.this;
            }

            public Comparable get(int v) {
                j0.checkElementIndex(v, this.size());
                Comparable comparable0 = RegularContiguousSet.this.first();
                return RegularContiguousSet.this.domain.offset(comparable0, ((long)v));
            }

            @Override
            public Object get(int v) {
                return this.get(v);
            }
        } : super.createAsList();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 descendingIterator() {
        return new P5(this, this.last());
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator descendingIterator() {
        return this.descendingIterator();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof RegularContiguousSet) || !this.domain.equals(((RegularContiguousSet)object0).domain) ? super.equals(object0) : this.first().equals(((RegularContiguousSet)object0).first()) && this.last().equals(((RegularContiguousSet)object0).last());
    }

    private static boolean equalsOrThrow(Comparable comparable0, Comparable comparable1) {
        return comparable1 != null && Range.compareOrThrow(comparable0, comparable1) == 0;
    }

    public Comparable first() {
        Comparable comparable0 = this.range.lowerBound.leastValueAbove(this.domain);
        Objects.requireNonNull(comparable0);
        return comparable0;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object first() {
        return this.first();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public int hashCode() {
        return m6.b(this);
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet headSetImpl(Comparable comparable0, boolean z) {
        return this.intersectionInCurrentDomain(Range.upTo(comparable0, BoundType.forBoolean(z)));
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
        return this.headSetImpl(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public int indexOf(Object object0) {
        if(this.contains(object0)) {
            Comparable comparable0 = this.first();
            Objects.requireNonNull(object0);
            return (int)this.domain.distance(comparable0, ((Comparable)object0));
        }
        return -1;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet intersection(ContiguousSet contiguousSet0) {
        j0.checkNotNull(contiguousSet0);
        j0.checkArgument(this.domain.equals(contiguousSet0.domain));
        if(contiguousSet0.isEmpty()) {
            return contiguousSet0;
        }
        Comparable comparable0 = (Comparable)H5.natural().max(this.first(), ((Comparable)contiguousSet0.first()));
        Comparable comparable1 = (Comparable)H5.natural().min(this.last(), ((Comparable)contiguousSet0.last()));
        return comparable0.compareTo(comparable1) <= 0 ? ContiguousSet.create(Range.closed(comparable0, comparable1), this.domain) : new EmptyContiguousSet(this.domain);
    }

    private ContiguousSet intersectionInCurrentDomain(Range range0) {
        return this.range.isConnected(range0) ? ContiguousSet.create(this.range.intersection(range0), this.domain) : new EmptyContiguousSet(this.domain);
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 iterator() {
        return new O5(this, this.first());
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator iterator() {
        return this.iterator();
    }

    public Comparable last() {
        Comparable comparable0 = this.range.upperBound.greatestValueBelow(this.domain);
        Objects.requireNonNull(comparable0);
        return comparable0;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object last() {
        return this.last();
    }

    @Override  // com.google.common.collect.ContiguousSet
    public Range range() {
        return this.range(BoundType.CLOSED, BoundType.CLOSED);
    }

    @Override  // com.google.common.collect.ContiguousSet
    public Range range(BoundType boundType0, BoundType boundType1) {
        return Range.create(this.range.lowerBound.withLowerBoundType(boundType0, this.domain), this.range.upperBound.withUpperBoundType(boundType1, this.domain));
    }

    @Override
    public int size() {
        Comparable comparable0 = this.first();
        Comparable comparable1 = this.last();
        long v = this.domain.distance(comparable0, comparable1);
        return v < 0x7FFFFFFFL ? ((int)v) + 1 : 0x7FFFFFFF;
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet subSetImpl(Comparable comparable0, boolean z, Comparable comparable1, boolean z1) {
        return comparable0.compareTo(comparable1) == 0 && !z && !z1 ? new EmptyContiguousSet(this.domain) : this.intersectionInCurrentDomain(Range.range(comparable0, BoundType.forBoolean(z), comparable1, BoundType.forBoolean(z1)));
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSetImpl(((Comparable)object0), z, ((Comparable)object1), z1);
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ContiguousSet tailSetImpl(Comparable comparable0, boolean z) {
        return this.intersectionInCurrentDomain(Range.downTo(comparable0, BoundType.forBoolean(z)));
    }

    @Override  // com.google.common.collect.ContiguousSet
    public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
        return this.tailSetImpl(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object writeReplace() {
        return new SerializedForm(this.range, this.domain, null);
    }
}

