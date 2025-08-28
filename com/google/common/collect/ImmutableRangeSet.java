package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

public final class ImmutableRangeSet extends N implements Serializable {
    final class AsSet extends ImmutableSortedSet {
        private final J0 domain;
        private transient Integer size;

        public AsSet(ImmutableRangeSet immutableRangeSet0, J0 j00) {
            ImmutableRangeSet.this = immutableRangeSet0;
            super(H5.natural());
            this.domain = j00;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            if(object0 == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.contains(((Comparable)object0));
            }
            catch(ClassCastException unused_ex) {
                return false;
            }
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet createDescendingSet() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public x7 descendingIterator() {
            return new h2(this);
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public Iterator descendingIterator() {
            return this.descendingIterator();
        }

        public ImmutableSortedSet headSetImpl(Comparable comparable0, boolean z) {
            return this.subSet(Range.upTo(comparable0, BoundType.forBoolean(z)));
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
            return this.headSetImpl(((Comparable)object0), z);
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public int indexOf(Object object0) {
            if(this.contains(object0)) {
                Objects.requireNonNull(object0);
                long v = 0L;
                for(Object object1: ImmutableRangeSet.this.ranges) {
                    Range range0 = (Range)object1;
                    if(range0.contains(((Comparable)object0))) {
                        return l.saturatedCast(v + ((long)ContiguousSet.create(range0, this.domain).indexOf(((Comparable)object0))));
                    }
                    v += (long)ContiguousSet.create(range0, this.domain).size();
                }
                throw new AssertionError("impossible");
            }
            return -1;
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableRangeSet.this.ranges.isPartialView();
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public x7 iterator() {
            return new g2(this);
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public Iterator iterator() {
            return this.iterator();
        }

        @Override
        public int size() {
            Integer integer0 = this.size;
            if(integer0 == null) {
                long v = 0L;
                for(Object object0: ImmutableRangeSet.this.ranges) {
                    v += (long)ContiguousSet.create(((Range)object0), this.domain).size();
                    if(v >= 0x7FFFFFFFL) {
                        break;
                    }
                }
                integer0 = l.saturatedCast(v);
                this.size = integer0;
            }
            return (int)integer0;
        }

        public ImmutableSortedSet subSet(Range range0) {
            return ImmutableRangeSet.this.subRangeSet(range0).asSet(this.domain);
        }

        // 去混淆评级： 低(20)
        public ImmutableSortedSet subSetImpl(Comparable comparable0, boolean z, Comparable comparable1, boolean z1) {
            return z || z1 || Range.compareOrThrow(comparable0, comparable1) != 0 ? this.subSet(Range.range(comparable0, BoundType.forBoolean(z), comparable1, BoundType.forBoolean(z1))) : ImmutableSortedSet.of();
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
            return this.subSetImpl(((Comparable)object0), z, ((Comparable)object1), z1);
        }

        public ImmutableSortedSet tailSetImpl(Comparable comparable0, boolean z) {
            return this.subSet(Range.downTo(comparable0, BoundType.forBoolean(z)));
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
            return this.tailSetImpl(((Comparable)object0), z);
        }

        @Override
        public String toString() {
            return ImmutableRangeSet.this.ranges.toString();
        }

        @Override  // com.google.common.collect.ImmutableSortedSet
        public Object writeReplace() {
            return new AsSetSerializedForm(ImmutableRangeSet.this.ranges, this.domain);
        }
    }

    static class AsSetSerializedForm implements Serializable {
        private final J0 domain;
        private final ImmutableList ranges;

        public AsSetSerializedForm(ImmutableList immutableList0, J0 j00) {
            super();
            this.ranges = immutableList0;
            this.domain = j00;
        }

        public Object readResolve() {
            return new ImmutableRangeSet(this.ranges).asSet(this.domain);
        }
    }

    final class ComplementRanges extends ImmutableList {
        private final boolean positiveBoundedAbove;
        private final boolean positiveBoundedBelow;
        private final int size;

        public ComplementRanges(ImmutableRangeSet immutableRangeSet0) {
            ImmutableRangeSet.this = immutableRangeSet0;
            super();
            boolean z = ((Range)immutableRangeSet0.ranges.get(0)).hasLowerBound();
            this.positiveBoundedBelow = z;
            boolean z1 = ((Range)D2.getLast(immutableRangeSet0.ranges)).hasUpperBound();
            this.positiveBoundedAbove = z1;
            int v = immutableRangeSet0.ranges.size();
            if(!z) {
                --v;
            }
            if(z1) {
                ++v;
            }
            this.size = v;
        }

        public Range get(int v) {
            Cut cut0;
            j0.checkElementIndex(v, this.size);
            if(this.positiveBoundedBelow) {
                if(v == 0) {
                    cut0 = Cut.belowAll();
                    return !this.positiveBoundedAbove || 0 != this.size - 1 ? Range.create(cut0, ((Range)ImmutableRangeSet.this.ranges.get(!this.positiveBoundedBelow)).lowerBound) : Range.create(cut0, Cut.aboveAll());
                }
                cut0 = ((Range)ImmutableRangeSet.this.ranges.get(v - 1)).upperBound;
                return !this.positiveBoundedAbove || v != this.size - 1 ? Range.create(cut0, ((Range)ImmutableRangeSet.this.ranges.get(v + !this.positiveBoundedBelow)).lowerBound) : Range.create(cut0, Cut.aboveAll());
            }
            cut0 = ((Range)ImmutableRangeSet.this.ranges.get(v)).upperBound;
            return !this.positiveBoundedAbove || v != this.size - 1 ? Range.create(cut0, ((Range)ImmutableRangeSet.this.ranges.get(v + !this.positiveBoundedBelow)).lowerBound) : Range.create(cut0, Cut.aboveAll());
        }

        @Override
        public Object get(int v) {
            return this.get(v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override
        public int size() {
            return this.size;
        }
    }

    static final class SerializedForm implements Serializable {
        private final ImmutableList ranges;

        public SerializedForm(ImmutableList immutableList0) {
            super();
            this.ranges = immutableList0;
        }

        public Object readResolve() {
            if(this.ranges.isEmpty()) {
                return ImmutableRangeSet.of();
            }
            ImmutableList immutableList0 = ImmutableList.of(Range.all());
            return this.ranges.equals(immutableList0) ? ImmutableRangeSet.all() : new ImmutableRangeSet(this.ranges);
        }
    }

    private static final ImmutableRangeSet ALL;
    private static final ImmutableRangeSet EMPTY;
    private transient ImmutableRangeSet complement;
    private final transient ImmutableList ranges;

    static {
        ImmutableRangeSet.EMPTY = new ImmutableRangeSet(ImmutableList.of());
        ImmutableRangeSet.ALL = new ImmutableRangeSet(ImmutableList.of(Range.all()));
    }

    public ImmutableRangeSet(ImmutableList immutableList0) {
        super();
        this.ranges = immutableList0;
    }

    private ImmutableRangeSet(ImmutableList immutableList0, ImmutableRangeSet immutableRangeSet0) {
        super();
        this.ranges = immutableList0;
        this.complement = immutableRangeSet0;
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void add(Range range0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void addAll(N5 n50) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void addAll(Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    public static ImmutableRangeSet all() {
        return ImmutableRangeSet.ALL;
    }

    public ImmutableSet asDescendingSetOfRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse());
    }

    @Override  // com.google.common.collect.N
    public Set asDescendingSetOfRanges() {
        return this.asDescendingSetOfRanges();
    }

    public ImmutableSet asRanges() {
        return this.ranges.isEmpty() ? ImmutableSet.of() : new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering());
    }

    @Override  // com.google.common.collect.N
    public Set asRanges() {
        return this.asRanges();
    }

    public ImmutableSortedSet asSet(J0 j00) {
        j0.checkNotNull(j00);
        if(this.isEmpty()) {
            return ImmutableSortedSet.of();
        }
        Range range0 = this.span().canonical(j00);
        if(!range0.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if(!range0.hasUpperBound()) {
            try {
                j00.maxValue();
                return new AsSet(this, j00);
            }
            catch(NoSuchElementException unused_ex) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AsSet(this, j00);
    }

    public static i2 builder() {
        return new i2();
    }

    @Override  // com.google.common.collect.N
    public void clear() {
        super.clear();
    }

    public ImmutableRangeSet complement() {
        ImmutableRangeSet immutableRangeSet0 = this.complement;
        if(immutableRangeSet0 != null) {
            return immutableRangeSet0;
        }
        if(this.ranges.isEmpty()) {
            ImmutableRangeSet immutableRangeSet1 = ImmutableRangeSet.all();
            this.complement = immutableRangeSet1;
            return immutableRangeSet1;
        }
        if(this.ranges.size() == 1 && ((Range)this.ranges.get(0)).equals(Range.all())) {
            ImmutableRangeSet immutableRangeSet2 = ImmutableRangeSet.of();
            this.complement = immutableRangeSet2;
            return immutableRangeSet2;
        }
        ImmutableRangeSet immutableRangeSet3 = new ImmutableRangeSet(new ComplementRanges(this), this);
        this.complement = immutableRangeSet3;
        return immutableRangeSet3;
    }

    @Override  // com.google.common.collect.N
    public N5 complement() {
        return this.complement();
    }

    @Override  // com.google.common.collect.N
    public boolean contains(Comparable comparable0) {
        return super.contains(comparable0);
    }

    public static ImmutableRangeSet copyOf(N5 n50) {
        j0.checkNotNull(n50);
        if(n50.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        if(n50.encloses(Range.all())) {
            return ImmutableRangeSet.all();
        }
        return !(n50 instanceof ImmutableRangeSet) || ((ImmutableRangeSet)n50).isPartialView() ? new ImmutableRangeSet(ImmutableList.copyOf(n50.asRanges())) : ((ImmutableRangeSet)n50);
    }

    public static ImmutableRangeSet copyOf(Iterable iterable0) {
        return new i2().addAll(iterable0).build();
    }

    public ImmutableRangeSet difference(N5 n50) {
        TreeRangeSet treeRangeSet0 = TreeRangeSet.create(this);
        treeRangeSet0.removeAll(n50);
        return ImmutableRangeSet.copyOf(treeRangeSet0);
    }

    @Override  // com.google.common.collect.N
    public boolean encloses(Range range0) {
        int v = q6.binarySearch(this.ranges, Range.lowerBoundFn(), range0.lowerBound, H5.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        return v != -1 && ((Range)this.ranges.get(v)).encloses(range0);
    }

    @Override  // com.google.common.collect.N
    public boolean enclosesAll(N5 n50) {
        return super.enclosesAll(n50);
    }

    @Override  // com.google.common.collect.N
    public boolean enclosesAll(Iterable iterable0) {
        return super.enclosesAll(iterable0);
    }

    @Override  // com.google.common.collect.N
    public boolean equals(Object object0) {
        return super.equals(object0);
    }

    private ImmutableList intersectRanges(Range range0) {
        if(!this.ranges.isEmpty() && !range0.isEmpty()) {
            if(range0.encloses(this.span())) {
                return this.ranges;
            }
            int v = range0.hasLowerBound() ? q6.binarySearch(this.ranges, Range.upperBoundFn(), range0.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
            int v1 = (range0.hasUpperBound() ? q6.binarySearch(this.ranges, Range.lowerBoundFn(), range0.upperBound, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : this.ranges.size()) - v;
            return v1 == 0 ? ImmutableList.of() : new ImmutableList(v1, v, range0) {
                final int val$fromIndex;
                final int val$length;
                final Range val$range;

                {
                    ImmutableRangeSet.this = immutableRangeSet0;
                    this.val$length = v;
                    this.val$fromIndex = v1;
                    this.val$range = range0;
                    super();
                }

                public Range get(int v) {
                    j0.checkElementIndex(v, this.val$length);
                    return v == 0 || v == this.val$length - 1 ? ((Range)ImmutableRangeSet.this.ranges.get(v + this.val$fromIndex)).intersection(this.val$range) : ((Range)ImmutableRangeSet.this.ranges.get(v + this.val$fromIndex));
                }

                @Override
                public Object get(int v) {
                    return this.get(v);
                }

                @Override  // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override
                public int size() {
                    return this.val$length;
                }
            };
        }
        return ImmutableList.of();
    }

    public ImmutableRangeSet intersection(N5 n50) {
        TreeRangeSet treeRangeSet0 = TreeRangeSet.create(this);
        treeRangeSet0.removeAll(n50.complement());
        return ImmutableRangeSet.copyOf(treeRangeSet0);
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.N
    public boolean intersects(Range range0) {
        int v = q6.binarySearch(this.ranges, Range.lowerBoundFn(), range0.lowerBound, H5.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
        return v >= this.ranges.size() || !((Range)this.ranges.get(v)).isConnected(range0) || ((Range)this.ranges.get(v)).intersection(range0).isEmpty() ? v > 0 && ((Range)this.ranges.get(v - 1)).isConnected(range0) && !((Range)this.ranges.get(v - 1)).intersection(range0).isEmpty() : true;
    }

    @Override  // com.google.common.collect.N
    public boolean isEmpty() {
        return this.ranges.isEmpty();
    }

    public boolean isPartialView() {
        return this.ranges.isPartialView();
    }

    public static ImmutableRangeSet of() {
        return ImmutableRangeSet.EMPTY;
    }

    public static ImmutableRangeSet of(Range range0) {
        j0.checkNotNull(range0);
        if(range0.isEmpty()) {
            return ImmutableRangeSet.of();
        }
        return range0.equals(Range.all()) ? ImmutableRangeSet.all() : new ImmutableRangeSet(ImmutableList.of(range0));
    }

    @Override  // com.google.common.collect.N
    public Range rangeContaining(Comparable comparable0) {
        Cut cut0 = Cut.belowValue(comparable0);
        int v = q6.binarySearch(this.ranges, Range.lowerBoundFn(), cut0, H5.natural(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(v != -1) {
            Range range0 = (Range)this.ranges.get(v);
            return range0.contains(comparable0) ? range0 : null;
        }
        return null;
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void remove(Range range0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void removeAll(N5 n50) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.N
    @Deprecated
    public void removeAll(Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.N
    public Range span() {
        if(this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        return Range.create(((Range)this.ranges.get(0)).lowerBound, ((Range)this.ranges.get(this.ranges.size() - 1)).upperBound);
    }

    public ImmutableRangeSet subRangeSet(Range range0) {
        if(!this.isEmpty()) {
            Range range1 = this.span();
            if(range0.encloses(range1)) {
                return this;
            }
            return range0.isConnected(range1) ? new ImmutableRangeSet(this.intersectRanges(range0)) : ImmutableRangeSet.of();
        }
        return ImmutableRangeSet.of();
    }

    @Override  // com.google.common.collect.N
    public N5 subRangeSet(Range range0) {
        return this.subRangeSet(range0);
    }

    public ImmutableRangeSet union(N5 n50) {
        return ImmutableRangeSet.unionOf(D2.concat(this.asRanges(), n50.asRanges()));
    }

    public static ImmutableRangeSet unionOf(Iterable iterable0) {
        return ImmutableRangeSet.copyOf(TreeRangeSet.create(iterable0));
    }

    public Object writeReplace() {
        return new SerializedForm(this.ranges);
    }
}

