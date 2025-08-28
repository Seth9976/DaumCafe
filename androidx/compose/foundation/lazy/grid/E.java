package androidx.compose.foundation.lazy.grid;

public final class e {
    public final long a;

    public e(long v) {
        super();
        this.a = v;
    }

    public static final e box-impl(long v) {
        return new e(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return e.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof e ? v == ((e)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final int getCurrentLineSpan-impl(long v) {
        return (int)v;
    }

    @Override
    public int hashCode() {
        return e.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return e.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "GridItemSpan(packedValue=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

