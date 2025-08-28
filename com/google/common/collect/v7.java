package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NavigableMap;

public final class v7 extends M {
    public final NavigableMap b;
    public final Range c;

    public v7(NavigableMap navigableMap0) {
        super();
        this.b = navigableMap0;
        this.c = Range.all();
    }

    public v7(NavigableMap navigableMap0, Range range0) {
        super();
        this.b = navigableMap0;
        this.c = range0;
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        Range range0 = this.c;
        NavigableMap navigableMap0 = this.b;
        if(!range0.hasLowerBound()) {
            return new j0(navigableMap0.values().iterator(), 8, this);
        }
        Map.Entry map$Entry0 = navigableMap0.lowerEntry(((Cut)range0.lowerEndpoint()));
        if(map$Entry0 == null) {
            return new j0(navigableMap0.values().iterator(), 8, this);
        }
        Cut cut0 = ((Range)map$Entry0.getValue()).upperBound;
        return range0.lowerBound.isLessThan(cut0) ? new j0(navigableMap0.tailMap(((Cut)map$Entry0.getKey()), true).values().iterator(), 8, this) : new j0(navigableMap0.tailMap(((Cut)range0.lowerEndpoint()), true).values().iterator(), 8, this);
    }

    @Override  // com.google.common.collect.M
    public final Iterator b() {
        Range range0 = this.c;
        R2 r20 = (R2)S2.peekingIterator((range0.hasUpperBound() ? this.b.headMap(((Cut)range0.upperEndpoint()), false).descendingMap().values() : this.b.descendingMap().values()).iterator());
        if(r20.hasNext()) {
            Cut cut0 = ((Range)r20.peek()).upperBound;
            if(range0.upperBound.isLessThan(cut0)) {
                r20.next();
            }
        }
        return new j0(r20, 9, this);
    }

    public final NavigableMap c(Range range0) {
        Range range1 = this.c;
        if(range0.isConnected(range1)) {
            Range range2 = range0.intersection(range1);
            return new v7(this.b, range2);
        }
        return ImmutableSortedMap.of();
    }

    @Override
    public Comparator comparator() {
        return H5.natural();
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.get(object0) != null;
    }

    public Range get(Object object0) {
        if(object0 instanceof Cut) {
            try {
                if(this.c.contains(((Cut)object0))) {
                    Map.Entry map$Entry0 = this.b.lowerEntry(((Cut)object0));
                    return map$Entry0 == null || !((Range)map$Entry0.getValue()).upperBound.equals(((Cut)object0)) ? null : ((Range)map$Entry0.getValue());
                }
                return null;
            }
            catch(ClassCastException unused_ex) {
            }
            return null;
        }
        return null;
    }

    @Override  // com.google.common.collect.M
    public Object get(Object object0) {
        return this.get(object0);
    }

    public NavigableMap headMap(Cut cut0, boolean z) {
        return this.c(Range.upTo(cut0, BoundType.forBoolean(z)));
    }

    @Override
    public NavigableMap headMap(Object object0, boolean z) {
        return this.headMap(((Cut)object0), z);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean isEmpty() {
        return this.c.equals(Range.all()) ? this.b.isEmpty() : !this.a().hasNext();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.collect.D4
    public int size() {
        return this.c.equals(Range.all()) ? this.b.size() : S2.size(this.a());
    }

    public NavigableMap subMap(Cut cut0, boolean z, Cut cut1, boolean z1) {
        return this.c(Range.range(cut0, BoundType.forBoolean(z), cut1, BoundType.forBoolean(z1)));
    }

    @Override
    public NavigableMap subMap(Object object0, boolean z, Object object1, boolean z1) {
        return this.subMap(((Cut)object0), z, ((Cut)object1), z1);
    }

    public NavigableMap tailMap(Cut cut0, boolean z) {
        return this.c(Range.downTo(cut0, BoundType.forBoolean(z)));
    }

    @Override
    public NavigableMap tailMap(Object object0, boolean z) {
        return this.tailMap(((Cut)object0), z);
    }
}

