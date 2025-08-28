package androidx.compose.ui.input.pointer;

public final class x {
    public final long a;

    public x(long v) {
        super();
        this.a = v;
    }

    public static final x box-impl(long v) {
        return new x(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return x.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof x ? v == ((x)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public final long getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return x.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return x.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "PointerId(value=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

