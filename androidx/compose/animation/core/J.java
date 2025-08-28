package androidx.compose.animation.core;

public final class j extends m {
    public static final int $stable = 8;
    public float a;
    public float b;
    public final int c;

    public j(float f, float f1) {
        super(null);
        this.a = f;
        this.b = f1;
        this.c = 2;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j && ((j)object0).a == this.a && ((j)object0).b == this.b;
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
            default: {
                return 0.0f;
            }
        }
    }

    @Override  // androidx.compose.animation.core.m
    public int getSize$animation_core_release() {
        return this.c;
    }

    public final float getV1() {
        return this.a;
    }

    public final float getV2() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.b) + Float.hashCode(this.a) * 0x1F;
    }

    public j newVector$animation_core_release() {
        return new j(0.0f, 0.0f);
    }

    @Override  // androidx.compose.animation.core.m
    public m newVector$animation_core_release() {
        return this.newVector$animation_core_release();
    }

    @Override  // androidx.compose.animation.core.m
    public void reset$animation_core_release() {
        this.a = 0.0f;
        this.b = 0.0f;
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
            }
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.a = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.b = f;
    }

    @Override
    public String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}

