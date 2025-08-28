package com.google.common.collect;

import androidx.compose.ui.contentcapture.a;
import com.google.common.base.Q;
import com.google.common.base.j0;
import com.google.common.base.k0;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

public final class Range extends RangeGwtSerializationDependencies implements k0, Serializable {
    static class RangeLexOrdering extends H5 implements Serializable {
        static final H5 INSTANCE;
        private static final long serialVersionUID;

        static {
            RangeLexOrdering.INSTANCE = new RangeLexOrdering();
        }

        private RangeLexOrdering() {
            super();
        }

        public int compare(Range range0, Range range1) {
            return x0.start().compare(range0.lowerBound, range1.lowerBound).compare(range0.upperBound, range1.upperBound).result();
        }

        @Override  // com.google.common.collect.H5
        public int compare(Object object0, Object object1) {
            return this.compare(((Range)object0), ((Range)object1));
        }
    }

    private static final Range ALL;
    final Cut lowerBound;
    private static final long serialVersionUID;
    final Cut upperBound;

    static {
        Range.ALL = new Range(Cut.belowAll(), Cut.aboveAll());
    }

    private Range(Cut cut0, Cut cut1) {
        super();
        this.lowerBound = (Cut)j0.checkNotNull(cut0);
        this.upperBound = (Cut)j0.checkNotNull(cut1);
        if(cut0.compareTo(cut1) <= 0 && cut0 != Cut.aboveAll() && cut1 != Cut.belowAll()) {
            return;
        }
        String s = Range.toString(cut0, cut1);
        throw new IllegalArgumentException((s.length() == 0 ? new String("Invalid range: ") : "Invalid range: " + s));
    }

    public static Range all() {
        return Range.ALL;
    }

    @Deprecated
    public boolean apply(Comparable comparable0) {
        return this.contains(comparable0);
    }

    @Override  // com.google.common.base.k0
    @Deprecated
    public boolean apply(Object object0) {
        return this.apply(((Comparable)object0));
    }

    public static Range atLeast(Comparable comparable0) {
        return Range.create(Cut.belowValue(comparable0), Cut.aboveAll());
    }

    public static Range atMost(Comparable comparable0) {
        return Range.create(Cut.belowAll(), Cut.aboveValue(comparable0));
    }

    public Range canonical(J0 j00) {
        j0.checkNotNull(j00);
        Cut cut0 = this.lowerBound.canonical(j00);
        Cut cut1 = this.upperBound.canonical(j00);
        return cut0 != this.lowerBound || cut1 != this.upperBound ? Range.create(cut0, cut1) : this;
    }

    public static Range closed(Comparable comparable0, Comparable comparable1) {
        return Range.create(Cut.belowValue(comparable0), Cut.aboveValue(comparable1));
    }

    public static Range closedOpen(Comparable comparable0, Comparable comparable1) {
        return Range.create(Cut.belowValue(comparable0), Cut.belowValue(comparable1));
    }

    public static int compareOrThrow(Comparable comparable0, Comparable comparable1) {
        return comparable0.compareTo(comparable1);
    }

    public boolean contains(Comparable comparable0) {
        j0.checkNotNull(comparable0);
        return this.lowerBound.isLessThan(comparable0) && !this.upperBound.isLessThan(comparable0);
    }

    public boolean containsAll(Iterable iterable0) {
        if(D2.isEmpty(iterable0)) {
            return true;
        }
        if(iterable0 instanceof SortedSet) {
            Comparator comparator0 = ((SortedSet)iterable0).comparator();
            if(H5.natural().equals(comparator0) || comparator0 == null) {
                return this.contains(((Comparable)((SortedSet)iterable0).first())) && this.contains(((Comparable)((SortedSet)iterable0).last()));
            }
        }
        for(Object object0: iterable0) {
            if(!this.contains(((Comparable)object0))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public static Range create(Cut cut0, Cut cut1) {
        return new Range(cut0, cut1);
    }

    public static Range downTo(Comparable comparable0, BoundType boundType0) {
        switch(J5.a[boundType0.ordinal()]) {
            case 1: {
                return Range.greaterThan(comparable0);
            }
            case 2: {
                return Range.atLeast(comparable0);
            }
            default: {
                throw new AssertionError();
            }
        }
    }

    public static Range encloseAll(Iterable iterable0) {
        j0.checkNotNull(iterable0);
        if(iterable0 instanceof SortedSet) {
            Comparator comparator0 = ((SortedSet)iterable0).comparator();
            if(H5.natural().equals(comparator0) || comparator0 == null) {
                return Range.closed(((Comparable)((SortedSet)iterable0).first()), ((Comparable)((SortedSet)iterable0).last()));
            }
        }
        Iterator iterator0 = iterable0.iterator();
        Object object0 = iterator0.next();
        Comparable comparable0 = (Comparable)j0.checkNotNull(((Comparable)object0));
        Comparable comparable1;
        for(comparable1 = comparable0; iterator0.hasNext(); comparable1 = (Comparable)H5.natural().max(comparable1, comparable2)) {
            Object object1 = iterator0.next();
            Comparable comparable2 = (Comparable)j0.checkNotNull(((Comparable)object1));
            comparable0 = (Comparable)H5.natural().min(comparable0, comparable2);
        }
        return Range.closed(comparable0, comparable1);
    }

    public boolean encloses(Range range0) {
        return this.lowerBound.compareTo(range0.lowerBound) <= 0 && this.upperBound.compareTo(range0.upperBound) >= 0;
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.k0
    public boolean equals(Object object0) {
        return object0 instanceof Range && this.lowerBound.equals(((Range)object0).lowerBound) && this.upperBound.equals(((Range)object0).upperBound);
    }

    public Range gap(Range range0) {
        if(this.lowerBound.compareTo(range0.upperBound) < 0 && range0.lowerBound.compareTo(this.upperBound) < 0) {
            String s = String.valueOf(this);
            String s1 = String.valueOf(range0);
            throw new IllegalArgumentException(a.n("Ranges have a nonempty intersection: ", s1.length() + (s.length() + 39), s, ", ", s1));
        }
        boolean z = this.lowerBound.compareTo(range0.lowerBound) < 0;
        Range range1 = z ? this : range0;
        if(!z) {
            range0 = this;
        }
        return Range.create(range1.upperBound, range0.lowerBound);
    }

    public static Range greaterThan(Comparable comparable0) {
        return Range.create(Cut.aboveValue(comparable0), Cut.aboveAll());
    }

    public boolean hasLowerBound() {
        return this.lowerBound != Cut.belowAll();
    }

    public boolean hasUpperBound() {
        return this.upperBound != Cut.aboveAll();
    }

    @Override
    public int hashCode() {
        return this.lowerBound.hashCode() * 0x1F + this.upperBound.hashCode();
    }

    public Range intersection(Range range0) {
        int v = this.lowerBound.compareTo(range0.lowerBound);
        int v1 = this.upperBound.compareTo(range0.upperBound);
        if(v >= 0 && v1 <= 0) {
            return this;
        }
        if(v <= 0 && v1 >= 0) {
            return range0;
        }
        Cut cut0 = v < 0 ? range0.lowerBound : this.lowerBound;
        Cut cut1 = v1 > 0 ? range0.upperBound : this.upperBound;
        j0.checkArgument(cut0.compareTo(cut1) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, range0);
        return Range.create(cut0, cut1);
    }

    public boolean isConnected(Range range0) {
        return this.lowerBound.compareTo(range0.upperBound) <= 0 && range0.lowerBound.compareTo(this.upperBound) <= 0;
    }

    public boolean isEmpty() {
        return this.lowerBound.equals(this.upperBound);
    }

    public static Range lessThan(Comparable comparable0) {
        return Range.create(Cut.belowAll(), Cut.belowValue(comparable0));
    }

    public static Q lowerBoundFn() {
        return K5.b;
    }

    public BoundType lowerBoundType() {
        return this.lowerBound.typeAsLowerBound();
    }

    public Comparable lowerEndpoint() {
        return this.lowerBound.endpoint();
    }

    public static Range open(Comparable comparable0, Comparable comparable1) {
        return Range.create(Cut.aboveValue(comparable0), Cut.belowValue(comparable1));
    }

    public static Range openClosed(Comparable comparable0, Comparable comparable1) {
        return Range.create(Cut.aboveValue(comparable0), Cut.aboveValue(comparable1));
    }

    public static Range range(Comparable comparable0, BoundType boundType0, Comparable comparable1, BoundType boundType1) {
        j0.checkNotNull(boundType0);
        j0.checkNotNull(boundType1);
        Cut cut0 = boundType0 == BoundType.OPEN ? Cut.aboveValue(comparable0) : Cut.belowValue(comparable0);
        return boundType1 == BoundType.OPEN ? Range.create(cut0, Cut.belowValue(comparable1)) : Range.create(cut0, Cut.aboveValue(comparable1));
    }

    public static H5 rangeLexOrdering() {
        return RangeLexOrdering.INSTANCE;
    }

    // 去混淆评级： 低(20)
    public Object readResolve() {
        return this.equals(Range.ALL) ? Range.all() : this;
    }

    public static Range singleton(Comparable comparable0) {
        return Range.closed(comparable0, comparable0);
    }

    public Range span(Range range0) {
        int v = this.lowerBound.compareTo(range0.lowerBound);
        int v1 = this.upperBound.compareTo(range0.upperBound);
        if(v <= 0 && v1 >= 0) {
            return this;
        }
        if(v >= 0 && v1 <= 0) {
            return range0;
        }
        Cut cut0 = v > 0 ? range0.lowerBound : this.lowerBound;
        return v1 < 0 ? Range.create(cut0, range0.upperBound) : Range.create(cut0, this.upperBound);
    }

    private static String toString(Cut cut0, Cut cut1) {
        StringBuilder stringBuilder0 = new StringBuilder(16);
        cut0.describeAsLowerBound(stringBuilder0);
        stringBuilder0.append("..");
        cut1.describeAsUpperBound(stringBuilder0);
        return stringBuilder0.toString();
    }

    @Override
    public String toString() {
        return Range.toString(this.lowerBound, this.upperBound);
    }

    public static Range upTo(Comparable comparable0, BoundType boundType0) {
        switch(J5.a[boundType0.ordinal()]) {
            case 1: {
                return Range.lessThan(comparable0);
            }
            case 2: {
                return Range.atMost(comparable0);
            }
            default: {
                throw new AssertionError();
            }
        }
    }

    public static Q upperBoundFn() {
        return L5.b;
    }

    public BoundType upperBoundType() {
        return this.upperBound.typeAsUpperBound();
    }

    public Comparable upperEndpoint() {
        return this.upperBound.endpoint();
    }
}

