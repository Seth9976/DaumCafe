package com.google.common.collect;

import com.google.common.base.j0;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.SortedSet;

public abstract class ContiguousSet extends ImmutableSortedSet {
    final J0 domain;

    public ContiguousSet(J0 j00) {
        super(H5.natural());
        this.domain = j00;
    }

    @Override  // com.google.common.collect.ImmutableSortedSetFauxverideShim
    @Deprecated
    public static p2 builder() {
        throw new UnsupportedOperationException();
    }

    public static ContiguousSet closed(int v, int v1) {
        return ContiguousSet.create(Range.closed(v, v1), J0.integers());
    }

    public static ContiguousSet closed(long v, long v1) {
        return ContiguousSet.create(Range.closed(v, v1), J0.longs());
    }

    public static ContiguousSet closedOpen(int v, int v1) {
        return ContiguousSet.create(Range.closedOpen(v, v1), J0.integers());
    }

    public static ContiguousSet closedOpen(long v, long v1) {
        return ContiguousSet.create(Range.closedOpen(v, v1), J0.longs());
    }

    public static ContiguousSet create(Range range0, J0 j00) {
        Range range1;
        j0.checkNotNull(range0);
        j0.checkNotNull(j00);
        try {
            range1 = range0.hasLowerBound() ? range0 : range0.intersection(Range.atLeast(j00.minValue()));
            if(!range0.hasUpperBound()) {
                range1 = range1.intersection(Range.atMost(j00.maxValue()));
            }
        }
        catch(NoSuchElementException noSuchElementException0) {
            throw new IllegalArgumentException(noSuchElementException0);
        }
        if(!range1.isEmpty()) {
            Comparable comparable0 = range0.lowerBound.leastValueAbove(j00);
            Objects.requireNonNull(comparable0);
            Comparable comparable1 = range0.upperBound.greatestValueBelow(j00);
            Objects.requireNonNull(comparable1);
            if(Range.compareOrThrow(comparable0, comparable1) <= 0) {
                return new RegularContiguousSet(range1, j00);
            }
        }
        return new EmptyContiguousSet(j00);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet createDescendingSet() {
        return new DescendingImmutableSortedSet(this);
    }

    public ContiguousSet headSet(Comparable comparable0) {
        return this.headSetImpl(((Comparable)j0.checkNotNull(comparable0)), false);
    }

    public ContiguousSet headSet(Comparable comparable0, boolean z) {
        return this.headSetImpl(((Comparable)j0.checkNotNull(comparable0)), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet headSet(Object object0) {
        return this.headSet(((Comparable)object0));
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet headSet(Object object0, boolean z) {
        return this.headSet(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public NavigableSet headSet(Object object0, boolean z) {
        return this.headSet(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public SortedSet headSet(Object object0) {
        return this.headSet(((Comparable)object0));
    }

    public abstract ContiguousSet headSetImpl(Comparable arg1, boolean arg2);

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
        return this.headSetImpl(((Comparable)object0), z);
    }

    public abstract ContiguousSet intersection(ContiguousSet arg1);

    public abstract Range range();

    public abstract Range range(BoundType arg1, BoundType arg2);

    public ContiguousSet subSet(Comparable comparable0, Comparable comparable1) {
        j0.checkNotNull(comparable0);
        j0.checkNotNull(comparable1);
        j0.checkArgument(this.comparator().compare(comparable0, comparable1) <= 0);
        return this.subSetImpl(comparable0, true, comparable1, false);
    }

    public ContiguousSet subSet(Comparable comparable0, boolean z, Comparable comparable1, boolean z1) {
        j0.checkNotNull(comparable0);
        j0.checkNotNull(comparable1);
        j0.checkArgument(this.comparator().compare(comparable0, comparable1) <= 0);
        return this.subSetImpl(comparable0, z, comparable1, z1);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet subSet(Object object0, Object object1) {
        return this.subSet(((Comparable)object0), ((Comparable)object1));
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSet(((Comparable)object0), z, ((Comparable)object1), z1);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSet(((Comparable)object0), z, ((Comparable)object1), z1);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public SortedSet subSet(Object object0, Object object1) {
        return this.subSet(((Comparable)object0), ((Comparable)object1));
    }

    public abstract ContiguousSet subSetImpl(Comparable arg1, boolean arg2, Comparable arg3, boolean arg4);

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSetImpl(((Comparable)object0), z, ((Comparable)object1), z1);
    }

    public ContiguousSet tailSet(Comparable comparable0) {
        return this.tailSetImpl(((Comparable)j0.checkNotNull(comparable0)), true);
    }

    public ContiguousSet tailSet(Comparable comparable0, boolean z) {
        return this.tailSetImpl(((Comparable)j0.checkNotNull(comparable0)), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet tailSet(Object object0) {
        return this.tailSet(((Comparable)object0));
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet tailSet(Object object0, boolean z) {
        return this.tailSet(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public NavigableSet tailSet(Object object0, boolean z) {
        return this.tailSet(((Comparable)object0), z);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public SortedSet tailSet(Object object0) {
        return this.tailSet(((Comparable)object0));
    }

    public abstract ContiguousSet tailSetImpl(Comparable arg1, boolean arg2);

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
        return this.tailSetImpl(((Comparable)object0), z);
    }

    @Override
    public String toString() {
        return this.range().toString();
    }
}

