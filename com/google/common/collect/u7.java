package com.google.common.collect;

import com.google.common.base.c0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NavigableMap;

public final class u7 extends M {
    public final NavigableMap b;
    public final v7 c;
    public final Range d;

    public u7(NavigableMap navigableMap0, Range range0) {
        super();
        this.b = navigableMap0;
        this.c = new v7(navigableMap0);
        this.d = range0;
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        I5 i50 = S2.peekingIterator((this.d.hasLowerBound() ? this.c.tailMap(((Cut)this.d.lowerEndpoint()), this.d.lowerBoundType() == BoundType.CLOSED).values() : this.c.values()).iterator());
        if(this.d.contains(Cut.belowAll()) && (!((R2)i50).hasNext() || ((Range)((R2)i50).peek()).lowerBound != Cut.belowAll())) {
            return new k5(this, Cut.belowAll(), i50, 5);
        }
        return ((R2)i50).hasNext() ? new k5(this, ((Range)((R2)i50).next()).upperBound, i50, 5) : O2.e;
    }

    @Override  // com.google.common.collect.M
    public final Iterator b() {
        Range range0 = this.d;
        Cut cut0 = range0.hasUpperBound() ? ((Cut)range0.upperEndpoint()) : Cut.aboveAll();
        boolean z = range0.hasUpperBound() && range0.upperBoundType() == BoundType.CLOSED;
        R2 r20 = (R2)S2.peekingIterator(this.c.headMap(cut0, z).descendingMap().values().iterator());
        boolean z1 = r20.hasNext();
        NavigableMap navigableMap0 = this.b;
        if(z1) {
            return ((Range)r20.peek()).upperBound == Cut.aboveAll() ? new k5(this, ((Cut)c0.firstNonNull(((Range)r20.next()).lowerBound, Cut.aboveAll())), r20, 6) : new k5(this, ((Cut)c0.firstNonNull(((Cut)navigableMap0.higherKey(((Range)r20.peek()).upperBound)), Cut.aboveAll())), r20, 6);
        }
        return range0.contains(Cut.belowAll()) && !navigableMap0.containsKey(Cut.belowAll()) ? new k5(this, ((Cut)c0.firstNonNull(((Cut)navigableMap0.higherKey(Cut.belowAll())), Cut.aboveAll())), r20, 6) : O2.e;
    }

    public final NavigableMap c(Range range0) {
        Range range1 = this.d;
        if(!range1.isConnected(range0)) {
            return ImmutableSortedMap.of();
        }
        Range range2 = range0.intersection(range1);
        return new u7(this.b, range2);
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
                Map.Entry map$Entry0 = this.tailMap(((Cut)object0), true).firstEntry();
                return map$Entry0 == null || !((Cut)map$Entry0.getKey()).equals(((Cut)object0)) ? null : ((Range)map$Entry0.getValue());
            }
            catch(ClassCastException unused_ex) {
            }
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

    @Override  // com.google.common.collect.D4
    public int size() {
        return S2.size(this.a());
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

