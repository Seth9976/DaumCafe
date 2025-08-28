package androidx.compose.animation.core;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r0 implements b {
    public static final int $stable = 8;
    public final I0 a;
    public final F0 b;
    public Object c;
    public Object d;
    public m e;
    public m f;
    public final m g;
    public long h;
    public m i;

    public r0(I0 i00, F0 f00, Object object0, Object object1, m m0) {
        super();
        m m1;
        this.a = i00;
        this.b = f00;
        this.c = object1;
        this.d = object0;
        this.e = (m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0);
        this.f = (m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object1);
        if(m0 == null) {
            m1 = n.newInstance(((m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0)));
        }
        else {
            m1 = n.copy(m0);
            if(m1 == null) {
                m1 = n.newInstance(((m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0)));
            }
        }
        this.g = m1;
        this.h = -1L;
    }

    public r0(I0 i00, F0 f00, Object object0, Object object1, m m0, int v, s s0) {
        if((v & 16) != 0) {
            m0 = null;
        }
        this(i00, f00, object0, object1, m0);
    }

    public r0(e e0, F0 f00, Object object0, Object object1, m m0) {
        this(e0.vectorize(f00), f00, object0, object1, m0);
    }

    public r0(e e0, F0 f00, Object object0, Object object1, m m0, int v, s s0) {
        if((v & 16) != 0) {
            m0 = null;
        }
        this(e0, f00, object0, object1, m0);
    }

    public final I0 getAnimationSpec$animation_core_release() {
        return this.a;
    }

    @Override  // androidx.compose.animation.core.b
    public long getDurationNanos() {
        if(this.h < 0L) {
            this.h = this.a.getDurationNanos(this.e, this.f, this.g);
        }
        return this.h;
    }

    public final Object getInitialValue() {
        return this.d;
    }

    public final Object getMutableInitialValue$animation_core_release() {
        return this.d;
    }

    public final Object getMutableTargetValue$animation_core_release() {
        return this.c;
    }

    @Override  // androidx.compose.animation.core.b
    public Object getTargetValue() {
        return this.c;
    }

    @Override  // androidx.compose.animation.core.b
    public F0 getTypeConverter() {
        return this.b;
    }

    @Override  // androidx.compose.animation.core.b
    public Object getValueFromNanos(long v) {
        if(!this.isFinishedFromNanos(v)) {
            m m0 = this.a.getValueFromNanos(v, this.e, this.f, this.g);
            int v1 = m0.getSize$animation_core_release();
            for(int v2 = 0; v2 < v1; ++v2) {
                if(Float.isNaN(m0.get$animation_core_release(v2))) {
                    d0.throwIllegalStateException(("AnimationVector cannot contain a NaN. " + m0 + ". Animation: " + this + ", playTimeNanos: " + v));
                }
            }
            return ((G0)this.getTypeConverter()).getConvertFromVector().invoke(m0);
        }
        return this.getTargetValue();
    }

    @Override  // androidx.compose.animation.core.b
    public m getVelocityVectorFromNanos(long v) {
        if(!this.isFinishedFromNanos(v)) {
            return this.a.getVelocityFromNanos(v, this.e, this.f, this.g);
        }
        m m0 = this.i;
        if(m0 == null) {
            m0 = this.a.getEndVelocity(this.e, this.f, this.g);
            this.i = m0;
        }
        return m0;
    }

    @Override  // androidx.compose.animation.core.b
    public boolean isFinishedFromNanos(long v) {
        return b.super.isFinishedFromNanos(v);
    }

    @Override  // androidx.compose.animation.core.b
    public boolean isInfinite() {
        return this.a.isInfinite();
    }

    public final void setMutableInitialValue$animation_core_release(Object object0) {
        if(!A.areEqual(object0, this.d)) {
            this.d = object0;
            this.e = (m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0);
            this.i = null;
            this.h = -1L;
        }
    }

    public final void setMutableTargetValue$animation_core_release(Object object0) {
        if(!A.areEqual(this.c, object0)) {
            this.c = object0;
            this.f = (m)((G0)this.getTypeConverter()).getConvertToVector().invoke(object0);
            this.i = null;
            this.h = -1L;
        }
    }

    @Override
    public String toString() {
        return "TargetBasedAnimation: " + this.getInitialValue() + " -> " + this.getTargetValue() + ",initial velocity: " + this.g + ", duration: " + AnimationKt.getDurationMillis(this) + " ms,animationSpec: " + this.a;
    }
}

