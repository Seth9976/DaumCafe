package O;

public final class i {
    public static final h Companion;
    public final long a;
    public static final long b;
    public static final long c;
    public static final long d;

    static {
        i.Companion = new h(null);
        i.b = 0L;
        i.c = 0x7F8000007F800000L;
        i.d = 0x7FC000007FC00000L;
    }

    public i(long v) {
        super();
        this.a = v;
    }

    public static final i box-impl(long v) {
        return new i(v);
    }

    public static final float component1-impl(long v) {
        return i.getX-impl(v);
    }

    public static final float component2-impl(long v) {
        return i.getY-impl(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final long copy-dBAh8RU(long v, float f, float f1) {
        return ((long)Float.floatToRawIntBits(f)) << 0x20 | ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL;
    }

    public static long copy-dBAh8RU$default(long v, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = Float.intBitsToFloat(((int)(v >> 0x20)));
        }
        if((v1 & 2) != 0) {
            f1 = Float.intBitsToFloat(((int)(0xFFFFFFFFL & v)));
        }
        return i.copy-dBAh8RU(v, f, f1);
    }

    public static final long div-tuRUvjQ(long v, float f) {
        return i.constructor-impl(((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) / f)) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) / f)) & 0xFFFFFFFFL);
    }

    @Override
    public boolean equals(Object object0) {
        return i.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof i ? v == ((i)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static final float getDistance-impl(long v) {
        float f = Float.intBitsToFloat(((int)(v >> 0x20)));
        float f1 = Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
        return (float)Math.sqrt(f1 * f1 + f * f);
    }

    public static final float getDistanceSquared-impl(long v) {
        float f = Float.intBitsToFloat(((int)(v >> 0x20)));
        float f1 = Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
        return f1 * f1 + f * f;
    }

    public static void getX$annotations() {
    }

    public static final float getX-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static void getY$annotations() {
    }

    public static final float getY-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public int hashCode() {
        return i.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final boolean isValid-impl(long v) [...] // Inlined contents

    public static final long minus-MK-Hz9U(long v, long v1) {
        return ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) - Float.intBitsToFloat(((int)(v1 >> 0x20))))) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) - Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL))))) & 0xFFFFFFFFL;
    }

    public static final long plus-MK-Hz9U(long v, long v1) {
        return ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL))) + Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))))) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v1 >> 0x20))) + Float.intBitsToFloat(((int)(v >> 0x20))))) << 0x20;
    }

    public static final long rem-tuRUvjQ(long v, float f) {
        return i.constructor-impl(((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) % f)) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) % f)) & 0xFFFFFFFFL);
    }

    public static final long times-tuRUvjQ(long v, float f) {
        return ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v >> 0x20))) * f)) << 0x20 | ((long)Float.floatToRawIntBits(Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) * f)) & 0xFFFFFFFFL;
    }

    @Override
    public String toString() {
        return i.toString-impl(this.a);
    }

    // 去混淆评级： 低(20)
    public static String toString-impl(long v) {
        return j.isSpecified-k-4lQ0M(v) ? "Offset(" + d.toStringAsFixed(i.getX-impl(v), 1) + ", " + d.toStringAsFixed(i.getY-impl(v), 1) + ')' : "Offset.Unspecified";
    }

    public static final long unaryMinus-F1C5BW0(long v) {
        return v ^ 0x8000000080000000L;
    }

    public final long unbox-impl() {
        return this.a;
    }
}

