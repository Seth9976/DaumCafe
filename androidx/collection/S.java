package androidx.collection;

public final class s {
    public final long packedValue;

    public s(long v) {
        super();
        this.packedValue = v;
    }

    public static final s box-impl(long v) {
        return new s(v);
    }

    public static final int component1-impl(long v) {
        return (int)(v >> 0x20);
    }

    public static final int component2-impl(long v) {
        return (int)(v & 0xFFFFFFFFL);
    }

    public static long constructor-impl(int v, int v1) {
        return ((long)v1) & 0xFFFFFFFFL | ((long)v) << 0x20;
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return s.equals-impl(this.packedValue, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof s ? v == ((s)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final int getFirst-impl(long v) {
        return (int)(v >> 0x20);
    }

    public static void getPackedValue$annotations() {
    }

    public static final int getSecond-impl(long v) {
        return (int)(v & 0xFFFFFFFFL);
    }

    @Override
    public int hashCode() {
        return s.hashCode-impl(this.packedValue);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return s.toString-impl(this.packedValue);
    }

    public static String toString-impl(long v) {
        return "(" + s.getFirst-impl(v) + ", " + s.getSecond-impl(v) + ')';
    }

    public final long unbox-impl() {
        return this.packedValue;
    }
}

