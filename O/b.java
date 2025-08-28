package O;

public final class b {
    public static final a Companion;
    public final long a;
    public static final long b;

    static {
        b.Companion = new a(null);
        b.b = c.CornerRadius$default(0.0f, 0.0f, 2, null);
    }

    public b(long v) {
        super();
        this.a = v;
    }

    public static final b box-impl(long v) {
        return new b(v);
    }

    public static final float component1-impl(long v) {
        return b.getX-impl(v);
    }

    public static final float component2-impl(long v) {
        return b.getY-impl(v);
    }

    public static long constructor-impl(long v) [...] // Inlined contents

    public static final long copy-OHQCggk(long v, float f, float f1) {
        return c.CornerRadius(f, f1);
    }

    public static long copy-OHQCggk$default(long v, float f, float f1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f = b.getX-impl(v);
        }
        if((v1 & 2) != 0) {
            f1 = b.getY-impl(v);
        }
        return b.copy-OHQCggk(v, f, f1);
    }

    public static final long div-Bz7bX_o(long v, float f) {
        return c.CornerRadius(b.getX-impl(v) / f, b.getY-impl(v) / f);
    }

    @Override
    public boolean equals(Object object0) {
        return b.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(long v, Object object0) {
        return object0 instanceof b ? v == ((b)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(long v, long v1) {
        return v == v1;
    }

    public static void getPackedValue$annotations() {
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
        return b.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    public static final long minus-vF7b-mM(long v, long v1) {
        return c.CornerRadius(b.getX-impl(v) - b.getX-impl(v1), b.getY-impl(v) - b.getY-impl(v1));
    }

    public static final long plus-vF7b-mM(long v, long v1) {
        return c.CornerRadius(b.getX-impl(v1) + b.getX-impl(v), b.getY-impl(v1) + b.getY-impl(v));
    }

    public static final long times-Bz7bX_o(long v, float f) {
        return c.CornerRadius(b.getX-impl(v) * f, b.getY-impl(v) * f);
    }

    @Override
    public String toString() {
        return b.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return Float.compare(b.getX-impl(v), b.getY-impl(v)) == 0 ? "CornerRadius.circular(" + d.toStringAsFixed(b.getX-impl(v), 1) + ')' : "CornerRadius.elliptical(" + d.toStringAsFixed(b.getX-impl(v), 1) + ", " + d.toStringAsFixed(b.getY-impl(v), 1) + ')';
    }

    public static final long unaryMinus-kKHJgLs(long v) {
        return c.CornerRadius(-b.getX-impl(v), -b.getY-impl(v));
    }

    public final long unbox-impl() {
        return this.a;
    }
}

