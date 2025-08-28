package androidx.compose.foundation.layout;

import androidx.compose.animation.core.J;
import g0.e;

public final class j1 implements J {
    public final float a;

    public j1(e e0) {
        super();
        this.a = e0.getDensity() * 51890.199219f;
    }

    public final float flingDistance(float f) {
        float f1 = WindowInsetsConnection_androidKt.a;
        float f2 = WindowInsetsConnection_androidKt.a;
        return Math.signum(f) * ((float)(Math.exp(WindowInsetsConnection_androidKt.b / WindowInsetsConnection_androidKt.c * h.INSTANCE.deceleration(f, f1 * this.a)) * ((double)(f2 * this.a))));
    }

    @Override  // androidx.compose.animation.core.J
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override  // androidx.compose.animation.core.J
    public long getDurationNanos(float f, float f1) {
        return (long)(Math.exp(h.INSTANCE.deceleration(f1, WindowInsetsConnection_androidKt.a * this.a) / WindowInsetsConnection_androidKt.c) * 1000000000.0);
    }

    @Override  // androidx.compose.animation.core.J
    public float getTargetValue(float f, float f1) {
        return this.flingDistance(f1) + f;
    }

    @Override  // androidx.compose.animation.core.J
    public float getValueFromNanos(long v, float f, float f1) {
        long v1 = this.getDurationNanos(0.0f, f1);
        float f2 = this.flingDistance(f1);
        return g.getDistanceCoefficient-impl(h.INSTANCE.flingPosition-LfoxSSI((v1 <= 0L ? 1.0f : ((float)v) / ((float)v1)))) * f2 + f;
    }

    @Override  // androidx.compose.animation.core.J
    public float getVelocityFromNanos(long v, float f, float f1) {
        long v1 = this.getDurationNanos(0.0f, f1);
        float f2 = this.flingDistance(f1);
        return g.getVelocityCoefficient-impl(h.INSTANCE.flingPosition-LfoxSSI((v1 <= 0L ? 1.0f : ((float)v) / ((float)v1)))) * f2 / ((float)v1) * 1000000000.0f;
    }
}

