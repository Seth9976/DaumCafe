package androidx.compose.animation.core;

import Z7.B;

public final class y implements b {
    public static final int $stable;
    public final M0 a;
    public final F0 b;
    public final Object c;
    public final m d;
    public final m e;
    public final m f;
    public final Object g;
    public final long h;

    public y(M0 m00, F0 f00, Object object0, m m0) {
        super();
        this.a = m00;
        this.b = f00;
        this.c = object0;
        m m1 = (m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0);
        this.d = m1;
        this.e = n.copy(m0);
        this.g = ((G0)this.getTypeConverter()).getConvertFromVector().invoke(((R0)m00).getTargetValue(m1, m0));
        this.h = ((R0)m00).getDurationNanos(m1, m0);
        m m2 = n.copy(((R0)m00).getVelocityFromNanos(this.getDurationNanos(), m1, m0));
        this.f = m2;
        int v = m2.getSize$animation_core_release();
        for(int v1 = 0; v1 < v; ++v1) {
            float f = B.coerceIn(this.f.get$animation_core_release(v1), -((R0)this.a).getAbsVelocityThreshold(), ((R0)this.a).getAbsVelocityThreshold());
            this.f.set$animation_core_release(v1, f);
        }
    }

    public y(z z0, F0 f00, Object object0, m m0) {
        this(((A)z0).vectorize(f00), f00, object0, m0);
    }

    public y(z z0, F0 f00, Object object0, Object object1) {
        this(((A)z0).vectorize(f00), ((G0)f00), object0, ((m)((G0)f00).getConvertToVector().invoke(object1)));
    }

    @Override  // androidx.compose.animation.core.b
    public long getDurationNanos() {
        return this.h;
    }

    public final Object getInitialValue() {
        return this.c;
    }

    public final m getInitialVelocityVector() {
        return this.e;
    }

    @Override  // androidx.compose.animation.core.b
    public Object getTargetValue() {
        return this.g;
    }

    @Override  // androidx.compose.animation.core.b
    public F0 getTypeConverter() {
        return this.b;
    }

    @Override  // androidx.compose.animation.core.b
    public Object getValueFromNanos(long v) {
        return this.isFinishedFromNanos(v) ? this.getTargetValue() : ((G0)this.getTypeConverter()).getConvertFromVector().invoke(((R0)this.a).getValueFromNanos(v, this.d, this.e));
    }

    @Override  // androidx.compose.animation.core.b
    public m getVelocityVectorFromNanos(long v) {
        return this.isFinishedFromNanos(v) ? this.f : ((R0)this.a).getVelocityFromNanos(v, this.d, this.e);
    }

    @Override  // androidx.compose.animation.core.b
    public boolean isFinishedFromNanos(long v) {
        return b.super.isFinishedFromNanos(v);
    }

    @Override  // androidx.compose.animation.core.b
    public boolean isInfinite() {
        return false;
    }
}

