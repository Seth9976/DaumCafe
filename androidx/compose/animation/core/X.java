package androidx.compose.animation.core;

import B.e;
import androidx.compose.ui.graphics.I;

public final class x implements D {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public x(float f, float f1, float f2, float f3) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        if(Float.isNaN(f) || Float.isNaN(f1) || Float.isNaN(f2) || Float.isNaN(f3)) {
            d0.throwIllegalArgumentException(("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f1 + ", " + f2 + ", " + f3 + '.'));
        }
        long v = I.computeCubicVerticalBounds(0.0f, f1, f3, 1.0f, new float[5], 0);
        this.e = Float.intBitsToFloat(((int)(v >> 0x20)));
        this.f = Float.intBitsToFloat(((int)(v & 0xFFFFFFFFL)));
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof x && this.a == ((x)object0).a && this.b == ((x)object0).b && this.c == ((x)object0).c && this.d == ((x)object0).d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + e.a(this.c, e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CubicBezierEasing(a=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", b=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", c=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", d=");
        return e.q(stringBuilder0, this.d, ')');
    }

    @Override  // androidx.compose.animation.core.D
    public float transform(float f) {
        if(f > 0.0f && f < 1.0f) {
            float f1 = this.a;
            float f2 = this.c;
            float f3 = I.findFirstCubicRoot(0.0f - f, f1 - f, f2 - f, 1.0f - f);
            float f4 = this.d;
            float f5 = this.b;
            if(Float.isNaN(f3)) {
                throw new IllegalArgumentException("The cubic curve with parameters (" + f1 + ", " + f5 + ", " + f2 + ", " + f4 + ") has no solution at " + f);
            }
            f = I.evaluateCubic(f5, f4, f3);
            float f6 = this.e;
            if(f < f6) {
                f = f6;
            }
            return f > this.f ? this.f : f;
        }
        return f;
    }
}

