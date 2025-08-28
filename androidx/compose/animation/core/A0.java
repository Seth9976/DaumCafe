package androidx.compose.animation.core;

public final class a0 {
    public final long a;

    public a0(long v) {
        super();
        this.a = v;
    }

    public static final a0 box-impl(long v) {
        return new a0(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final long copy-XB9eQnU(long v, float f, float f1) {
        return k0.Motion(f, f1);
    }

    public static long copy-XB9eQnU$default(long v, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = a0.getValue-impl(v);
        }
        if((v1 & 2) != 0) {
            f1 = a0.getVelocity-impl(v);
        }
        return a0.copy-XB9eQnU(v, f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        return a0.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof a0 ? v == ((a0)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public final long getPackedValue() {
        return this.a;
    }

    public static final float getValue-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static final float getVelocity-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public int hashCode() {
        return a0.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return a0.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "Motion(packedValue=" + v + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

