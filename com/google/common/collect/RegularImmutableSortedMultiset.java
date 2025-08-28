package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

final class RegularImmutableSortedMultiset extends ImmutableSortedMultiset {
    static final ImmutableSortedMultiset NATURAL_EMPTY_MULTISET;
    private static final long[] ZERO_CUMULATIVE_COUNTS;
    private final transient long[] cumulativeCounts;
    final transient RegularImmutableSortedSet elementSet;
    private final transient int length;
    private final transient int offset;

    static {
        RegularImmutableSortedMultiset.ZERO_CUMULATIVE_COUNTS = new long[]{0L};
        RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET = new RegularImmutableSortedMultiset(H5.natural());
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet regularImmutableSortedSet0, long[] arr_v, int v, int v1) {
        super();
        this.elementSet = regularImmutableSortedSet0;
        this.cumulativeCounts = arr_v;
        this.offset = v;
        this.length = v1;
    }

    public RegularImmutableSortedMultiset(Comparator comparator0) {
        super();
        this.elementSet = ImmutableSortedSet.emptySet(comparator0);
        this.cumulativeCounts = RegularImmutableSortedMultiset.ZERO_CUMULATIVE_COUNTS;
        this.offset = 0;
        this.length = 0;
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public int count(Object object0) {
        int v = this.elementSet.indexOf(object0);
        return v < 0 ? 0 : this.getCount(v);
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedSet elementSet() {
        return this.elementSet;
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public NavigableSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public Set elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public SortedSet elementSet() {
        return this.elementSet();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public i5 firstEntry() {
        return this.isEmpty() ? null : this.getEntry(0);
    }

    private int getCount(int v) {
        return (int)(this.cumulativeCounts[this.offset + v + 1] - this.cumulativeCounts[this.offset + v]);
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public i5 getEntry(int v) {
        return y5.immutableEntry(this.elementSet.asList().get(v), this.getCount(v));
    }

    public ImmutableSortedMultiset getSubMultiset(int v, int v1) {
        j0.checkPositionIndexes(v, v1, this.length);
        if(v == v1) {
            return ImmutableSortedMultiset.emptyMultiset(this.comparator());
        }
        return v != 0 || v1 != this.length ? new RegularImmutableSortedMultiset(this.elementSet.getSubSet(v, v1), this.cumulativeCounts, this.offset + v, v1 - v) : this;
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedMultiset headMultiset(Object object0, BoundType boundType0) {
        return j0.checkNotNull(boundType0) == BoundType.CLOSED ? this.getSubMultiset(0, this.elementSet.headIndex(object0, true)) : this.getSubMultiset(0, this.elementSet.headIndex(object0, false));
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public s6 headMultiset(Object object0, BoundType boundType0) {
        return this.headMultiset(object0, boundType0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.offset > 0 || this.length < this.cumulativeCounts.length - 1;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public i5 lastEntry() {
        return this.isEmpty() ? null : this.getEntry(this.length - 1);
    }

    @Override  // com.google.common.collect.s6, com.google.common.collect.j5
    public int size() {
        return l.saturatedCast(this.cumulativeCounts[this.length + this.offset] - this.cumulativeCounts[this.offset]);
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public ImmutableSortedMultiset tailMultiset(Object object0, BoundType boundType0) {
        return j0.checkNotNull(boundType0) == BoundType.CLOSED ? this.getSubMultiset(this.elementSet.tailIndex(object0, true), this.length) : this.getSubMultiset(this.elementSet.tailIndex(object0, false), this.length);
    }

    @Override  // com.google.common.collect.ImmutableSortedMultiset
    public s6 tailMultiset(Object object0, BoundType boundType0) {
        return this.tailMultiset(object0, boundType0);
    }
}

