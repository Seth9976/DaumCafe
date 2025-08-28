package O;

public final class r {
    public static final q Companion;
    public final long a;
    public static final long b;
    public static final long c;

    static {
        r.Companion = new q(null);
        r.b = 0L;
        r.c = 0x7FC000007FC00000L;
    }

    public r(long v) {
        super();
        this.a = v;
    }

    public static final r box-impl(long v) {
        return new r(v);
    }

    public static final float component1-impl(long v) {
        return r.getWidth-impl(v);
    }

    public static final float component2-impl(long v) {
        return r.getHeight-impl(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final long copy-xjbvk4A(long v, float f, float f1) {
        return ((long)Float.floatToRawIntBits(f)) << 0x20 | ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL;
    }

    public static long copy-xjbvk4A$default(long v, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = Float.intBitsToFloat(((int)(v >> 0x20)));
        }
        if((v1 & 2) != 0) {
            f1 = Float.intBitsToFloat(((int)(0xFFFFFFFFL & v)));
        }
        return r.copy-xjbvk4A(v, f, f1);
    }

    public static final long div-7Ah8Wj8(long v, float f) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return r.constructor-impl(((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) / f)) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) / f)) & 0xFFFFFFFFL);
    }

    @Override
    public boolean equals(Object object0) {
        return r.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof r ? v == ((r)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static void getHeight$annotations() {
    }

    public static final float getHeight-impl(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    public static void getMaxDimension$annotations() {
    }

    public static final float getMaxDimension-impl(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return Math.max(Float.intBitsToFloat(((int)(v >> 0x20 & 0x7FFFFFFFL))), Float.intBitsToFloat(((int)(v & 0x7FFFFFFFL))));
    }

    public static void getMinDimension$annotations() {
    }

    public static final float getMinDimension-impl(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return Math.min(Float.intBitsToFloat(((int)(v >> 0x20 & 0x7FFFFFFFL))), Float.intBitsToFloat(((int)(v & 0x7FFFFFFFL))));
    }

    public static void getPackedValue$annotations() {
    }

    public static void getWidth$annotations() {
    }

    public static final float getWidth-impl(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final boolean isEmpty-impl(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return true;
    }

    public static final long times-7Ah8Wj8(long v, float f) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) * f)) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) * f)) & 0xFFFFFFFFL;
    }

    @Override
    public String toString() {
        return r.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return v == 0x7FC000007FC00000L ? "Size.Unspecified" : "Size(" + d.toStringAsFixed(r.getWidth-impl(v), 1) + ", " + d.toStringAsFixed(r.getHeight-impl(v), 1) + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

