package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.NavigableMap;

public final class w7 extends M {
    public final Range b;
    public final Range c;
    public final NavigableMap d;
    public final v7 e;

    public w7(Range range0, Range range1, NavigableMap navigableMap0) {
        super();
        this.b = (Range)j0.checkNotNull(range0);
        this.c = (Range)j0.checkNotNull(range1);
        this.d = (NavigableMap)j0.checkNotNull(navigableMap0);
        this.e = new v7(navigableMap0);
    }

    @Override  // com.google.common.collect.D4
    public final Iterator a() {
        Iterator iterator0;
        Range range0 = this.c;
        if(range0.isEmpty()) {
            return O2.e;
        }
        boolean z = false;
        Range range1 = this.b;
        if(range1.upperBound.isLessThan(range0.lowerBound)) {
            return O2.e;
        }
        if(range1.lowerBound.isLessThan(range0.lowerBound)) {
            iterator0 = this.e.tailMap(range0.lowerBound, false).values().iterator();
        }
        else {
            Cut cut0 = (Cut)range1.lowerBound.endpoint();
            if(range1.lowerBoundType() == BoundType.CLOSED) {
                z = true;
            }
            iterator0 = this.d.tailMap(cut0, z).values().iterator();
        }
        Cut cut1 = Cut.belowValue(range0.upperBound);
        return new k5(this, iterator0, ((Cut)H5.natural().min(range1.upperBound, cut1)), 7);
    }

    @Override  // com.google.common.collect.M
    public final Iterator b() {
        Range range0 = this.c;
        if(range0.isEmpty()) {
            return O2.e;
        }
        Cut cut0 = Cut.belowValue(range0.upperBound);
        Cut cut1 = (Cut)H5.natural().min(this.b.upperBound, cut0);
        Cut cut2 = (Cut)cut1.endpoint();
        return cut1.typeAsUpperBound() == BoundType.CLOSED ? new com.google.common.collect.j0(this.d.headMap(cut2, true).descendingMap().values().iterator(), 10, this) : new com.google.common.collect.j0(this.d.headMap(cut2, false).descendingMap().values().iterator(), 10, this);
    }

    public final NavigableMap c(Range range0) {
        Range range1 = this.b;
        return !range0.isConnected(range1) ? ImmutableSortedMap.of() : new w7(range1.intersection(range0), this.c, this.d);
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
        Range range0 = this.c;
        if(object0 instanceof Cut) {
            try {
                if(this.b.contains(((Cut)object0)) && ((Cut)object0).compareTo(range0.lowerBound) >= 0 && ((Cut)object0).compareTo(range0.upperBound) < 0) {
                    boolean z = ((Cut)object0).equals(range0.lowerBound);
                    NavigableMap navigableMap0 = this.d;
                    if(z) {
                        Map.Entry map$Entry0 = navigableMap0.floorEntry(((Cut)object0));
                        Object object1 = map$Entry0 == null ? null : map$Entry0.getValue();
                        return ((Range)object1) == null || ((Range)object1).upperBound.compareTo(range0.lowerBound) <= 0 ? null : ((Range)object1).intersection(range0);
                    }
                    Range range1 = (Range)navigableMap0.get(((Cut)object0));
                    return range1 == null ? null : range1.intersection(range0);
                }
                return null;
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

