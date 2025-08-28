package androidx.compose.ui.node;

public final class q {
    public final long a;

    public q(long v) {
        super();
        this.a = v;
    }

    public static final q box-impl(long v) {
        return new q(v);
    }

    public static final int compareTo-S_HNhKs(long v, long v1) {
        boolean z = q.isInLayer-impl(v);
        if(z != q.isInLayer-impl(v1)) {
            return z ? -1 : 1;
        }
        return (int)Math.signum(q.getDistance-impl(v) - q.getDistance-impl(v1));
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return q.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof q ? v == ((q)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final float getDistance-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public final long getPackedValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return q.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final boolean isInLayer-impl(long v) {
        return ((int)(v & 0xFFFFFFFFL)) != 0;
    }

    @Override
    public String toString() {
        return q.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "DistanceAndInLayer(packedValue=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

