package androidx.compose.animation.core;

import kotlin.jvm.internal.A;

public final class n0 implements I0 {
    public final I0 a;
    public final long b;

    public n0(I0 i00, long v) {
        super();
        this.a = i00;
        this.b = v;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof n0 ? ((n0)object0).b == this.b && A.areEqual(((n0)object0).a, this.a) : false;
    }

    @Override  // androidx.compose.animation.core.I0
    public long getDurationNanos(m m0, m m1, m m2) {
        return this.a.getDurationNanos(m0, m1, m2) + this.b;
    }

    @Override  // androidx.compose.animation.core.I0
    public m getEndVelocity(m m0, m m1, m m2) {
        return I0.super.getEndVelocity(m0, m1, m2);
    }

    public final long getStartDelayNanos() {
        return this.b;
    }

    @Override  // androidx.compose.animation.core.I0
    public m getValueFromNanos(long v, m m0, m m1, m m2) {
        return v < this.b ? m0 : this.a.getValueFromNanos(v - this.b, m0, m1, m2);
    }

    public final I0 getVectorizedAnimationSpec() {
        return this.a;
    }

    @Override  // androidx.compose.animation.core.I0
    public m getVelocityFromNanos(long v, m m0, m m1, m m2) {
        return v < this.b ? m2 : this.a.getVelocityFromNanos(v - this.b, m0, m1, m2);
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.animation.core.I0
    public boolean isInfinite() {
        return this.a.isInfinite();
    }
}

