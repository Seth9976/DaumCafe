package kotlin;

public final class z implements Comparable {
    public static final y Companion = null;
    public static final int MAX_VALUE = -1;
    public static final int MIN_VALUE = 0;
    public static final int SIZE_BITS = 0x20;
    public static final int SIZE_BYTES = 4;
    public final int b;

    static {
        z.Companion = new y(null);
    }

    public z(int v) {
        super();
        this.b = v;
    }

    public static final z box-impl(int v) {
        return new z(v);
    }

    @Override
    public int compareTo(Object object0) {
        return M.uintCompare(this.unbox-impl(), ((z)object0).unbox-impl());
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return z.equals-impl(this.b, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof z ? v == ((z)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    public static void getData$annotations() {
    }

    @Override
    public int hashCode() {
        return z.hashCode-impl(this.b);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    @Override
    public String toString() {
        return z.toString-impl(this.b);
    }

    public static String toString-impl(int v) {
        return String.valueOf(((long)v) & 0xFFFFFFFFL);
    }

    public final int unbox-impl() {
        return this.b;
    }
}

