package androidx.compose.material.ripple;

import O.i;
import O.j;
import O.r;
import g0.e;

public abstract class f {
    public static final float a;

    static {
        f.a = 10.0f;
    }

    public static final float getRippleEndRadius-cSwnlzA(e e0, boolean z, long v) {
        float f = i.getDistance-impl(j.Offset(r.getWidth-impl(v), r.getHeight-impl(v))) / 2.0f;
        return z ? f + e0.toPx-0680j_4(f.a) : f;
    }

    public static final float getRippleStartRadius-uvyYCjk(long v) {
        return Math.max(r.getWidth-impl(v), r.getHeight-impl(v)) * 0.3f;
    }
}

