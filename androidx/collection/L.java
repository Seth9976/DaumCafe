package androidx.collection;

public final class l {
    public final long packedValue;

    public l(long v) {
        super();
        this.packedValue = v;
    }

    public static final l box-impl(long v) {
        return new l(v);
    }

    public static final float component1-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static final float component2-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    public static long constructor-impl(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return l.equals-impl(this.packedValue, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof l ? v == ((l)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final float getFirst-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static void getPackedValue$annotations() {
    }

    public static final float getSecond-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public int hashCode() {
        return l.hashCode-impl(this.packedValue);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return l.toString-impl(this.packedValue);
    }

    public static String toString-impl(long v) {
        return "(" + Float.intBitsToFloat(((int)(v >> 0x20))) + ", " + Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) + ')';
    }

    public final long unbox-impl() {
        return this.packedValue;
    }
}

