package O;

import U7.a;

public abstract class j {
    public static final long Offset(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    // 去混淆评级： 低(20)
    public static final boolean isFinite-k-4lQ0M(long v) [...] // Inlined contents

    public static void isFinite-k-4lQ0M$annotations(long v) {
    }

    public static final boolean isSpecified-k-4lQ0M(long v) {
        return (v & 0x7FFFFFFF7FFFFFFFL) != 0x7FC000007FC00000L;
    }

    public static void isSpecified-k-4lQ0M$annotations(long v) {
    }

    public static final boolean isUnspecified-k-4lQ0M(long v) {
        return (v & 0x7FFFFFFF7FFFFFFFL) == 0x7FC000007FC00000L;
    }

    public static void isUnspecified-k-4lQ0M$annotations(long v) {
    }

    public static final long lerp-Wko1d7g(long v, long v1, float f) {
        return ((long)Float.floatToRawIntBits(f * Float.intBitsToFloat(((int)(v1 >> 0x20))) + (1.0f - f) * Float.intBitsToFloat(((int)(v >> 0x20))))) << 0x20 | ((long)Float.floatToRawIntBits(f * Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL))) + (1.0f - f) * Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))))) & 0xFFFFFFFFL;
    }

    public static final long takeOrElse-3MmeM6k(long v, a a0) {
        return j.isSpecified-k-4lQ0M(v) ? v : ((i)a0.invoke()).unbox-impl();
    }
}

