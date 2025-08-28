package androidx.compose.animation;

import androidx.compose.animation.core.J;
import g0.e;

public final class l0 implements J {
    public static final int $stable;
    public final E a;

    public l0(e e0) {
        super();
        this.a = new E(m0.getPlatformFlingScrollFriction(), e0);
    }

    @Override  // androidx.compose.animation.core.J
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override  // androidx.compose.animation.core.J
    public long getDurationNanos(float f, float f1) {
        return this.a.flingDuration(f1) * 1000000L;
    }

    @Override  // androidx.compose.animation.core.J
    public float getTargetValue(float f, float f1) {
        return Math.signum(f1) * this.a.flingDistance(f1) + f;
    }

    @Override  // androidx.compose.animation.core.J
    public float getValueFromNanos(long v, float f, float f1) {
        return this.a.flingInfo(f1).position(v / 1000000L) + f;
    }

    @Override  // androidx.compose.animation.core.J
    public float getVelocityFromNanos(long v, float f, float f1) {
        return this.a.flingInfo(f1).velocity(v / 1000000L);
    }
}

