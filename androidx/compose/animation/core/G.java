package androidx.compose.animation.core;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.jvm.internal.s;

public final class g implements a2 {
    public static final int $stable;
    public final F0 b;
    public final D0 c;
    public m d;
    public long e;
    public long f;
    public boolean g;

    public g(F0 f00, Object object0, m m0, long v, long v1, boolean z) {
        super();
        m m1;
        this.b = f00;
        this.c = S1.mutableStateOf$default(object0, null, 2, null);
        if(m0 == null) {
            m1 = h.createZeroVectorFrom(f00, object0);
        }
        else {
            m1 = n.copy(m0);
            if(m1 == null) {
                m1 = h.createZeroVectorFrom(f00, object0);
            }
        }
        this.d = m1;
        this.e = v;
        this.f = v1;
        this.g = z;
    }

    public g(F0 f00, Object object0, m m0, long v, long v1, boolean z, int v2, s s0) {
        this(f00, object0, ((v2 & 4) == 0 ? m0 : null), ((v2 & 8) == 0 ? v : 0x8000000000000000L), ((v2 & 16) == 0 ? v1 : 0x8000000000000000L), ((v2 & 0x20) == 0 ? z : false));
    }

    public final long getFinishedTimeNanos() {
        return this.f;
    }

    public final long getLastFrameTimeNanos() {
        return this.e;
    }

    public final F0 getTypeConverter() {
        return this.b;
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        return this.c.getValue();
    }

    public final Object getVelocity() {
        return ((G0)this.b).getConvertFromVector().invoke(this.d);
    }

    public final m getVelocityVector() {
        return this.d;
    }

    public final boolean isRunning() {
        return this.g;
    }

    public final void setFinishedTimeNanos$animation_core_release(long v) {
        this.f = v;
    }

    public final void setLastFrameTimeNanos$animation_core_release(long v) {
        this.e = v;
    }

    public final void setRunning$animation_core_release(boolean z) {
        this.g = z;
    }

    public void setValue$animation_core_release(Object object0) {
        this.c.setValue(object0);
    }

    public final void setVelocityVector$animation_core_release(m m0) {
        this.d = m0;
    }

    @Override
    public String toString() {
        return "AnimationState(value=" + this.getValue() + ", velocity=" + this.getVelocity() + ", isRunning=" + this.g + ", lastFrameTimeNanos=" + this.e + ", finishedTimeNanos=" + this.f + ')';
    }
}

