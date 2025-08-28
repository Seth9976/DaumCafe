package O;

import U7.a;

public abstract class s {
    public static final long Size(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static final long getCenter-uvyYCjk(long v) {
        if(v == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Size is unspecified");
        }
        return j.Offset(Float.intBitsToFloat(((int)(v >> 0x20))) / 2.0f, Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))) / 2.0f);
    }

    public static void getCenter-uvyYCjk$annotations(long v) {
    }

    public static final boolean isSpecified-uvyYCjk(long v) {
        return v != 0x7FC000007FC00000L;
    }

    public static void isSpecified-uvyYCjk$annotations(long v) {
    }

    public static final boolean isUnspecified-uvyYCjk(long v) {
        return v == 0x7FC000007FC00000L;
    }

    public static void isUnspecified-uvyYCjk$annotations(long v) {
    }

    public static final long lerp-VgWVRYQ(long v, long v1, float f) {
        if(v == 0x7FC000007FC00000L || v1 == 0x7FC000007FC00000L) {
            e.throwIllegalStateException("Offset is unspecified");
        }
        return ((long)Float.floatToRawIntBits(f * Float.intBitsToFloat(((int)(v1 >> 0x20))) + (1.0f - f) * Float.intBitsToFloat(((int)(v >> 0x20))))) << 0x20 | ((long)Float.floatToRawIntBits(f * Float.intBitsToFloat(((int)(v1 & 0xFFFFFFFFL))) + (1.0f - f) * Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL))))) & 0xFFFFFFFFL;
    }

    public static final long takeOrElse-TmRCtEA(long v, a a0) {
        return v == 0x7FC000007FC00000L ? ((r)a0.invoke()).unbox-impl() : v;
    }

    public static final long times-d16Qtg0(double f, long v) {
        return r.times-7Ah8Wj8(v, ((float)f));
    }

    public static final long times-d16Qtg0(float f, long v) {
        return r.times-7Ah8Wj8(v, f);
    }

    public static final long times-d16Qtg0(int v, long v1) {
        return r.times-7Ah8Wj8(v1, ((float)v));
    }

    public static final l toRect-uvyYCjk(long v) {
        return m.Rect-tz77jQw(i.Companion.getZero-F1C5BW0(), v);
    }
}

