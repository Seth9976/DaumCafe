package androidx.compose.animation.core;

import B.e;

public final class l extends m {
    public static final int $stable = 8;
    public float a;
    public float b;
    public float c;
    public float d;
    public final int e;

    public l(float f, float f1, float f2, float f3) {
        super(null);
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = 4;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof l && ((l)object0).a == this.a && ((l)object0).b == this.b && ((l)object0).c == this.c && ((l)object0).d == this.d;
    }

    @Override  // androidx.compose.animation.core.m
    public float get$animation_core_release(int v) {
        switch(v) {
            case 0: {
                return this.a;
            }
            case 1: {
                return this.b;
            }
            case 2: {
                return this.c;
            }
            case 3: {
                return this.d;
            }
            default: {
                return 0.0f;
            }
        }
    }

    @Override  // androidx.compose.animation.core.m
    public int getSize$animation_core_release() {
        return this.e;
    }

    public final float getV1() {
        return this.a;
    }

    public final float getV2() {
        return this.b;
    }

    public final float getV3() {
        return this.c;
    }

    public final float getV4() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + e.a(this.c, e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F);
    }

    public l newVector$animation_core_release() {
        return new l(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override  // androidx.compose.animation.core.m
    public m newVector$animation_core_release() {
        return this.newVector$animation_core_release();
    }

    @Override  // androidx.compose.animation.core.m
    public void reset$animation_core_release() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override  // androidx.compose.animation.core.m
    public void set$animation_core_release(int v, float f) {
        switch(v) {
            case 0: {
                this.a = f;
                return;
            }
            case 1: {
                this.b = f;
                return;
            }
            case 2: {
                this.c = f;
                return;
            }
            case 3: {
                this.d = f;
            }
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.a = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.b = f;
    }

    public final void setV3$animation_core_release(float f) {
        this.c = f;
    }

    public final void setV4$animation_core_release(float f) {
        this.d = f;
    }

    @Override
    public String toString() {
        return "AnimationVector4D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c + ", v4 = " + this.d;
    }
}

