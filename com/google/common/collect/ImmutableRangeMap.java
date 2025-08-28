package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NoSuchElementException;

public class ImmutableRangeMap implements M5, Serializable {
    static class SerializedForm implements Serializable {
        private final ImmutableMap mapOfRanges;
        private static final long serialVersionUID;

        public SerializedForm(ImmutableMap immutableMap0) {
            super();
            this.mapOfRanges = immutableMap0;
        }

        public Object createRangeMap() {
            f2 f20 = new f2();
            for(Object object0: this.mapOfRanges.entrySet()) {
                f20.put(((Range)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
            }
            return f20.build();
        }

        public Object readResolve() {
            return this.mapOfRanges.isEmpty() ? ImmutableRangeMap.of() : this.createRangeMap();
        }
    }

    private static final ImmutableRangeMap EMPTY;
    private final transient ImmutableList ranges;
    private static final long serialVersionUID;
    private final transient ImmutableList values;

    static {
        ImmutableRangeMap.EMPTY = new ImmutableRangeMap(ImmutableList.of(), ImmutableList.of());
    }

    public ImmutableRangeMap(ImmutableList immutableList0, ImmutableList immutableList1) {
        super();
        this.ranges = immutableList0;
        this.values = immutableList1;
    }

    public ImmutableMap asDescendingMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges.reverse(), Range.rangeLexOrdering().reverse()), this.values.reverse());
    }

    @Override  // com.google.common.collect.M5
    public Map asDescendingMapOfRanges() {
        return this.asDescendingMapOfRanges();
    }

    public ImmutableMap asMapOfRanges() {
        return this.ranges.isEmpty() ? ImmutableMap.of() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.ranges, Range.rangeLexOrdering()), this.values);
    }

    @Override  // com.google.common.collect.M5
    public Map asMapOfRanges() {
        return this.asMapOfRanges();
    }

    public static f2 builder() {
        return new f2();
    }

    @Override  // com.google.common.collect.M5
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public static ImmutableRangeMap copyOf(M5 m50) {
        if(m50 instanceof ImmutableRangeMap) {
            return (ImmutableRangeMap)m50;
        }
        Map map0 = m50.asMapOfRanges();
        R1 r10 = new R1(map0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        R1 r11 = new R1(map0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        for(Object object0: map0.entrySet()) {
            r10.add(((Range)((Map.Entry)object0).getKey()));
            r11.add(((Map.Entry)object0).getValue());
        }
        return new ImmutableRangeMap(r10.build(), r11.build());
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.M5
    public boolean equals(Object object0) {
        return object0 instanceof M5 ? this.asMapOfRanges().equals(((M5)object0).asMapOfRanges()) : false;
    }

    @Override  // com.google.common.collect.M5
    public Object get(Comparable comparable0) {
        Cut cut0 = Cut.belowValue(comparable0);
        int v = q6.binarySearch(this.ranges, Range.lowerBoundFn(), cut0, SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(v == -1) {
            return null;
        }
        return ((Range)this.ranges.get(v)).contains(comparable0) ? this.values.get(v) : null;
    }

    @Override  // com.google.common.collect.M5
    public Map.Entry getEntry(Comparable comparable0) {
        Cut cut0 = Cut.belowValue(comparable0);
        int v = q6.binarySearch(this.ranges, Range.lowerBoundFn(), cut0, SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if(v == -1) {
            return null;
        }
        Range range0 = (Range)this.ranges.get(v);
        return range0.contains(comparable0) ? T4.immutableEntry(range0, this.values.get(v)) : null;
    }

    @Override  // com.google.common.collect.M5
    public int hashCode() {
        return this.asMapOfRanges().hashCode();
    }

    public static ImmutableRangeMap of() {
        return ImmutableRangeMap.EMPTY;
    }

    public static ImmutableRangeMap of(Range range0, Object object0) {
        return new ImmutableRangeMap(ImmutableList.of(range0), ImmutableList.of(object0));
    }

    @Override  // com.google.common.collect.M5
    @Deprecated
    public final void put(Range range0, Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.M5
    @Deprecated
    public final void putAll(M5 m50) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.M5
    @Deprecated
    public final void putCoalescing(Range range0, Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.M5
    @Deprecated
    public final void remove(Range range0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.M5
    public Range span() {
        if(this.ranges.isEmpty()) {
            throw new NoSuchElementException();
        }
        Range range0 = (Range)this.ranges.get(0);
        Range range1 = (Range)this.ranges.get(this.ranges.size() - 1);
        return Range.create(range0.lowerBound, range1.upperBound);
    }

    public ImmutableRangeMap subRangeMap(Range range0) {
        if(((Range)j0.checkNotNull(range0)).isEmpty()) {
            return ImmutableRangeMap.of();
        }
        if(!this.ranges.isEmpty() && !range0.encloses(this.span())) {
            int v = q6.binarySearch(this.ranges, Range.upperBoundFn(), range0.lowerBound, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
            int v1 = q6.binarySearch(this.ranges, Range.lowerBoundFn(), range0.upperBound, SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER);
            return v >= v1 ? ImmutableRangeMap.of() : new ImmutableRangeMap(new ImmutableList(v1 - v, v, range0) {
                final int val$len;
                final int val$off;
                final Range val$range;

                {
                    ImmutableRangeMap.this = immutableRangeMap0;
                    this.val$len = v;
                    this.val$off = v1;
                    this.val$range = range0;
                    super();
                }

                public Range get(int v) {
                    j0.checkElementIndex(v, this.val$len);
                    return v == 0 || v == this.val$len - 1 ? ((Range)ImmutableRangeMap.this.ranges.get(v + this.val$off)).intersection(this.val$range) : ((Range)ImmutableRangeMap.this.ranges.get(v + this.val$off));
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
                    return this.val$len;
                }
            }, this.values.subList(v, v1), range0, this) {
                final ImmutableRangeMap val$outer;
                final Range val$range;

                {
                    this.val$range = range0;
                    this.val$outer = immutableRangeMap1;
                    super(immutableList0, immutableList1);
                }

                @Override  // com.google.common.collect.ImmutableRangeMap
                public Map asDescendingMapOfRanges() {
                    return super.asDescendingMapOfRanges();
                }

                @Override  // com.google.common.collect.ImmutableRangeMap
                public Map asMapOfRanges() {
                    return super.asMapOfRanges();
                }

                @Override  // com.google.common.collect.ImmutableRangeMap
                public ImmutableRangeMap subRangeMap(Range range0) {
                    if(this.val$range.isConnected(range0)) {
                        Range range1 = range0.intersection(this.val$range);
                        return this.val$outer.subRangeMap(range1);
                    }
                    return ImmutableRangeMap.of();
                }

                @Override  // com.google.common.collect.ImmutableRangeMap
                public M5 subRangeMap(Range range0) {
                    return this.subRangeMap(range0);
                }
            };
        }
        return this;
    }

    @Override  // com.google.common.collect.M5
    public M5 subRangeMap(Range range0) {
        return this.subRangeMap(range0);
    }

    @Override  // com.google.common.collect.M5
    public String toString() {
        return this.asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new SerializedForm(this.asMapOfRanges());
    }
}

