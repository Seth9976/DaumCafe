package androidx.compose.animation.core;

import B.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l0 implements H {
    public static final int $stable;
    public final float a;
    public final float b;
    public final Object c;

    public l0() {
        this(0.0f, 0.0f, null, 7, null);
    }

    public l0(float f, float f1, Object object0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = object0;
    }

    public l0(float f, float f1, Object object0, int v, s s0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        if((v & 2) != 0) {
            f1 = 1500.0f;
        }
        if((v & 4) != 0) {
            object0 = null;
        }
        this(f, f1, object0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l0 && ((l0)object0).a == this.a && ((l0)object0).b == this.b && A.areEqual(((l0)object0).c, this.c);
    }

    public final float getDampingRatio() {
        return this.a;
    }

    public final float getStiffness() {
        return this.b;
    }

    public final Object getVisibilityThreshold() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c == null ? Float.hashCode(this.b) + e.a(this.a, 0, 0x1F) : Float.hashCode(this.b) + e.a(this.a, this.c.hashCode() * 0x1F, 0x1F);
    }

    @Override  // androidx.compose.animation.core.H
    public I0 vectorize(F0 f00) {
        return this.vectorize(f00);
    }

    @Override  // androidx.compose.animation.core.H
    public O0 vectorize(F0 f00) {
        return this.vectorize(f00);
    }

    public Y0 vectorize(F0 f00) {
        m m0 = f.access$convert(f00, this.c);
        return new Y0(this.a, this.b, m0);
    }
}

