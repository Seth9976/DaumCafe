package androidx.compose.material3.carousel;

public final class b {
    public static final int $stable;
    public static final a Companion;
    public final int a;
    public final float b;
    public final int c;
    public final float d;
    public final int e;
    public final float f;
    public final int g;

    static {
        b.Companion = new a(null);
    }

    public b(int v, float f, int v1, float f1, int v2, float f2, int v3) {
        super();
        this.a = v;
        this.b = f;
        this.c = v1;
        this.d = f1;
        this.e = v2;
        this.f = f2;
        this.g = v3;
    }

    public static final float access$cost(b b0, float f) {
        float f1 = b0.b;
        float f2 = b0.f;
        int v = b0.c;
        int v1 = b0.g;
        if(v1 > 0 && v > 0 && b0.e > 0) {
            return f2 <= b0.d || b0.d <= f1 ? 3.402823E+38f : ((float)b0.a) * Math.abs(f - f2);
        }
        return v1 <= 0 || v <= 0 || f2 > f1 ? ((float)b0.a) * Math.abs(f - f2) : 3.402823E+38f;
    }

    public final int getLargeCount() {
        return this.g;
    }

    public final float getLargeSize() {
        return this.f;
    }

    public final int getMediumCount() {
        return this.e;
    }

    public final float getMediumSize() {
        return this.d;
    }

    public final int getSmallCount() {
        return this.c;
    }

    public final float getSmallSize() {
        return this.b;
    }

    public final int itemCount() {
        return this.g + this.e + this.c;
    }
}

