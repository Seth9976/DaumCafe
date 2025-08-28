package androidx.core.util;

import Z7.j;
import android.util.Range;

public abstract class p {
    public static final Range and(Range range0, Range range1) {
        return range0.intersect(range1);
    }

    public static final Range plus(Range range0, Range range1) {
        return range0.extend(range1);
    }

    public static final Range plus(Range range0, Comparable comparable0) {
        return range0.extend(comparable0);
    }

    public static final Range rangeTo(Comparable comparable0, Comparable comparable1) {
        return new Range(comparable0, comparable1);
    }

    public static final j toClosedRange(Range range0) {
        return new o(range0);
    }

    public static final Range toRange(j j0) {
        return new Range(j0.getStart(), j0.getEndInclusive());
    }
}

