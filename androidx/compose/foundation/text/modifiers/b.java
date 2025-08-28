package androidx.compose.foundation.text.modifiers;

import g0.e;

public final class b {
    public static final a Companion;
    public final long a;
    public static final long b;

    static {
        b.Companion = new a(null);
        b.b = b.constructor-impl(NaNf, NaNf);
    }

    public b(long v) {
        super();
        this.a = v;
    }

    public static final long access$getUnspecified$cp() {
        return b.b;
    }

    public static final b box-impl(long v) {
        return new b(v);
    }

    public static long constructor-impl(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static long constructor-impl(e e0) {
        return b.constructor-impl(e0.getDensity(), e0.getFontScale());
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

    public static final float getDensity-impl(long v) {
        return Float.intBitsToFloat(((int)(v >> 0x20)));
    }

    public static final float getFontScale-impl(long v) {
        return Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public int hashCode() {
        return b.hashCode-impl(this.a);
    }

    public static int hashCode-impl(long v) {
        return Long.hashCode(v);
    }

    @Override
    public String toString() {
        return b.toString-impl(this.a);
    }

    public static String toString-impl(long v) {
        return "InlineDensity(density=" + b.getDensity-impl(v) + ", fontScale=" + b.getFontScale-impl(v) + ')';
    }

    public final long unbox-impl() {
        return this.a;
    }
}

