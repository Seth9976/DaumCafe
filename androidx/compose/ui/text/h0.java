package androidx.compose.ui.text;

public final class h0 {
    public static final g0 Companion;
    public final long a;
    public static final long b;

    static {
        h0.Companion = new g0(null);
        h0.b = i0.TextRange(0);
    }

    public h0(long v) {
        super();
        this.a = v;
    }

    public static final long access$getZero$cp() {
        return h0.b;
    }

    public static final h0 box-impl(long v) {
        return new h0(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final boolean contains-5zc-tL8(long v, long v1) {
        return h0.getMin-impl(v) <= h0.getMin-impl(v1) && h0.getMax-impl(v1) <= h0.getMax-impl(v);
    }

    public static final boolean contains-impl(long v, int v1) {
        return v1 < h0.getMax-impl(v) && h0.getMin-impl(v) <= v1;
    }

    @Override
    public boolean equals(Object object0) {
        return h0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof h0 ? v == ((h0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final boolean getCollapsed-impl(long v) {
        return h0.getStart-impl(v) == h0.getEnd-impl(v);
    }

    public static final int getEnd-impl(long v) {
        return (int)(v & 0xFFFFFFFFL);
    }

    public static final int getLength-impl(long v) {
        return h0.getMax-impl(v) - h0.getMin-impl(v);
    }

    public static final int getMax-impl(long v) {
        return h0.getStart-impl(v) <= h0.getEnd-impl(v) ? h0.getEnd-impl(v) : h0.getStart-impl(v);
    }

    public static final int getMin-impl(long v) {
        return h0.getStart-impl(v) <= h0.getEnd-impl(v) ? h0.getStart-impl(v) : h0.getEnd-impl(v);
    }

    public static final boolean getReversed-impl(long v) {
        return h0.getStart-impl(v) > h0.getEnd-impl(v);
    }

    public static final int getStart-impl(long v) {
        return (int)(v >> 0x20);
    }

    @Override
    public int hashCode() {
        return h0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final boolean intersects-5zc-tL8(long v, long v1) {
        return h0.getMin-impl(v) < h0.getMax-impl(v1) && h0.getMin-impl(v1) < h0.getMax-impl(v);
    }

    @Override
    public String toString() {
        return h0.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "TextRange(" + h0.getStart-impl(v) + ", " + h0.getEnd-impl(v) + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

