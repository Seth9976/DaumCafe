package androidx.compose.animation.core;

public final class i extends m {
    public static final int $stable = 8;
    public float a;
    public final int b;

    public i(float f) {
        super(null);
        this.a = f;
        this.b = 1;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof i && ((i)object0).a == this.a;
    }

    @Override  // androidx.compose.animation.core.m
    public float get$animation_core_release(int v) {
        return v == 0 ? this.a : 0.0f;
    }

    @Override  // androidx.compose.animation.core.m
    public int getSize$animation_core_release() {
        return this.b;
    }

    public final float getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.a);
    }

    public i newVector$animation_core_release() {
        return new i(0.0f);
    }

    @Override  // androidx.compose.animation.core.m
    public m newVector$animation_core_release() {
        return this.newVector$animation_core_release();
    }

    @Override  // androidx.compose.animation.core.m
    public void reset$animation_core_release() {
        this.a = 0.0f;
    }

    @Override  // androidx.compose.animation.core.m
    public void set$animation_core_release(int v, float f) {
        if(v == 0) {
            this.a = f;
        }
    }

    public final void setValue$animation_core_release(float f) {
        this.a = f;
    }

    @Override
    public String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}

