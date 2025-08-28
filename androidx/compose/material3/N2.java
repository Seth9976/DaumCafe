package androidx.compose.material3;

public final class n2 {
    public static final m2 Companion;
    public final long a;
    public static final long b;

    static {
        n2.Companion = new m2(null);
        n2.b = SliderKt.SliderRange(NaNf, NaNf);
    }

    public n2(long v) {
        super();
        this.a = v;
    }

    public static final long access$getUnspecified$cp() {
        return n2.b;
    }

    public static final n2 box-impl(long v) {
        return new n2(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return n2.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof n2 ? v == ((n2)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static void getEndInclusive$annotations() {
    }

    public static final float getEndInclusive-impl(long v) {
        if(v == n2.b) {
            throw new IllegalStateException("SliderRange is unspecified");
        }
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    public final long getPackedValue() {
        return this.a;
    }

    public static void getStart$annotations() {
    }

    public static final float getStart-impl(long v) {
        if(v == n2.b) {
            throw new IllegalStateException("SliderRange is unspecified");
        }
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    @Override
    public int hashCode() {
        return n2.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return n2.toString-impl(this.a);
    }

    // 去混淆评级： 低(20)
    public static String toString-impl(long v) {
        return SliderKt.isSpecified-If1S1O4(v) ? n2.getStart-impl(v) + ".." + n2.getEndInclusive-impl(v) : "FloatRange.Unspecified";
    }

    public final long unbox-impl() {
        return this.a;
    }
}

