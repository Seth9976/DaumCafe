package androidx.compose.animation.core;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;

public final class d {
    public static final int $stable = 8;
    public final F0 a;
    public final Object b;
    public final long c;
    public final a d;
    public final D0 e;
    public m f;
    public long g;
    public long h;
    public final D0 i;

    public d(Object object0, F0 f00, m m0, long v, Object object1, long v1, boolean z, a a0) {
        super();
        this.a = f00;
        this.b = object1;
        this.c = v1;
        this.d = a0;
        this.e = S1.mutableStateOf$default(object0, null, 2, null);
        this.f = n.copy(m0);
        this.g = v;
        this.h = 0x8000000000000000L;
        this.i = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    public final void cancelAnimation() {
        this.setRunning$animation_core_release(false);
        this.d.invoke();
    }

    public final long getFinishedTimeNanos() {
        return this.h;
    }

    public final long getLastFrameTimeNanos() {
        return this.g;
    }

    public final long getStartTimeNanos() {
        return this.c;
    }

    public final Object getTargetValue() {
        return this.b;
    }

    public final F0 getTypeConverter() {
        return this.a;
    }

    public final Object getValue() {
        return this.e.getValue();
    }

    public final Object getVelocity() {
        return ((G0)this.a).getConvertFromVector().invoke(this.f);
    }

    public final m getVelocityVector() {
        return this.f;
    }

    public final boolean isRunning() {
        return ((Boolean)this.i.getValue()).booleanValue();
    }

    public final void setFinishedTimeNanos$animation_core_release(long v) {
        this.h = v;
    }

    public final void setLastFrameTimeNanos$animation_core_release(long v) {
        this.g = v;
    }

    public final void setRunning$animation_core_release(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }

    public final void setValue$animation_core_release(Object object0) {
        this.e.setValue(object0);
    }

    public final void setVelocityVector$animation_core_release(m m0) {
        this.f = m0;
    }

    public final g toAnimationState() {
        Object object0 = this.getValue();
        m m0 = this.f;
        long v = this.g;
        long v1 = this.h;
        boolean z = this.isRunning();
        return new g(this.a, object0, m0, v, v1, z);
    }
}

