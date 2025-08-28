package O;

public abstract class c {
    public static final long CornerRadius(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static long CornerRadius$default(float f, float f1, int v, Object object0) {
        if((v & 2) != 0) {
            f1 = f;
        }
        return c.CornerRadius(f, f1);
    }

    public static final long lerp-3Ry4LBc(long v, long v1, float f) {
        return c.CornerRadius(f * b.getX-impl(v1) + (1.0f - f) * b.getX-impl(v), f * b.getY-impl(v1) + (1.0f - f) * b.getY-impl(v));
    }
}

