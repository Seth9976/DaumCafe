package androidx.compose.foundation.layout;

public final class g {
    public final long a;

    public g(long v) {
        super();
        this.a = v;
    }

    public static final g box-impl(long v) {
        return new g(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return g.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof g ? v == ((g)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final float getDistanceCoefficient-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static final float getVelocityCoefficient-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public int hashCode() {
        return g.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return g.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "FlingResult(packedValue=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

