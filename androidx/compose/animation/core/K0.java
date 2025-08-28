package androidx.compose.animation.core;

public abstract class k0 {
    public static final long Motion(float f, float f1) {
        return ((long)Float.floatToRawIntBits(f1)) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f)) << 0x20;
    }

    public static final float getUNSET() [...] // Inlined contents
}

