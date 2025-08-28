package i0;

import W7.d;

public abstract class b {
    public static final float fastCbrt(float f) {
        float f1 = Float.intBitsToFloat(((int)((((long)Float.floatToRawIntBits(f)) & 0x1FFFFFFFFL) / 3L)) + 0x2A510554);
        float f2 = f1 - (f1 - f / (f1 * f1)) * 0.333333f;
        return f2 - (f2 - f / (f2 * f2)) * 0.333333f;
    }

    public static final double fastCoerceAtLeast(double f, double f1) {
        return f < f1 ? f1 : f;
    }

    public static final float fastCoerceAtLeast(float f, float f1) {
        return f < f1 ? f1 : f;
    }

    public static final double fastCoerceAtMost(double f, double f1) {
        return f > f1 ? f1 : f;
    }

    public static final float fastCoerceAtMost(float f, float f1) {
        return f > f1 ? f1 : f;
    }

    public static final double fastCoerceIn(double f, double f1, double f2) {
        if(f < f1) {
            f = f1;
        }
        return f > f2 ? f2 : f;
    }

    public static final float fastCoerceIn(float f, float f1, float f2) {
        if(f < f1) {
            f = f1;
        }
        return f > f2 ? f2 : f;
    }

    public static final float fastMaxOf(float f, float f1, float f2, float f3) {
        return Math.max(f, Math.max(f1, Math.max(f2, f3)));
    }

    public static final float fastMinOf(float f, float f1, float f2, float f3) {
        return Math.min(f, Math.min(f1, Math.min(f2, f3)));
    }

    public static final float lerp(float f, float f1, float f2) [...] // Inlined contents

    public static final int lerp(int v, int v1, float f) {
        return v + ((int)Math.round(((double)(v1 - v)) * ((double)f)));
    }

    public static final long lerp(long v, long v1, float f) {
        return d.roundToLong(((double)(v1 - v)) * ((double)f)) + v;
    }
}

