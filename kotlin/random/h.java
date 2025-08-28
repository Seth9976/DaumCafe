package kotlin.random;

import Z7.q;
import Z7.v;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final g Random(int v) {
        return new XorWowRandom(v, v >> 0x1F);
    }

    public static final g Random(long v) {
        return new XorWowRandom(((int)v), ((int)(v >> 0x20)));
    }

    public static final String boundsErrorMessage(Object object0, Object object1) {
        A.checkNotNullParameter(object0, "from");
        A.checkNotNullParameter(object1, "until");
        return "Random range is empty: [" + object0 + ", " + object1 + ").";
    }

    public static final void checkRangeBounds(double f, double f1) {
        if(f1 <= f) {
            throw new IllegalArgumentException(h.boundsErrorMessage(f, f1).toString());
        }
    }

    public static final void checkRangeBounds(int v, int v1) {
        if(v1 <= v) {
            throw new IllegalArgumentException(h.boundsErrorMessage(v, v1).toString());
        }
    }

    public static final void checkRangeBounds(long v, long v1) {
        if(v1 <= v) {
            throw new IllegalArgumentException(h.boundsErrorMessage(v, v1).toString());
        }
    }

    public static final int fastLog2(int v) {
        return 0x1F - Integer.numberOfLeadingZeros(v);
    }

    public static final int nextInt(g g0, q q0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(q0, "range");
        if(q0.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + q0);
        }
        if(q0.getLast() < 0x7FFFFFFF) {
            return g0.nextInt(q0.getFirst(), q0.getLast() + 1);
        }
        return q0.getFirst() <= 0x80000000 ? g0.nextInt() : g0.nextInt(q0.getFirst() - 1, q0.getLast()) + 1;
    }

    public static final long nextLong(g g0, v v0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(v0, "range");
        if(v0.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + v0);
        }
        if(Long.compare(v0.getLast(), 0x7FFFFFFFFFFFFFFFL) < 0) {
            return g0.nextLong(v0.getFirst(), v0.getLast() + 1L);
        }
        return v0.getFirst() <= 0x8000000000000000L ? g0.nextLong() : g0.nextLong(v0.getFirst() - 1L, v0.getLast()) + 1L;
    }

    public static final int takeUpperBits(int v, int v1) {
        return v >>> 0x20 - v1 & -v1 >> 0x1F;
    }
}

