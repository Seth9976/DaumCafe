package androidx.compose.animation.core;

import kotlin.jvm.internal.u;

public abstract class h {
    public static final g AnimationState(float f, float f1, long v, long v1, boolean z) {
        i i0 = n.AnimationVector(f1);
        return new g(H0.getVectorConverter(u.INSTANCE), f, i0, v, v1, z);
    }

    public static final g AnimationState(F0 f00, Object object0, Object object1, long v, long v1, boolean z) {
        return new g(((G0)f00), object0, ((m)((G0)f00).getConvertToVector().invoke(object1)), v, v1, z);
    }

    public static g AnimationState$default(float f, float f1, long v, long v1, boolean z, int v2, Object object0) {
        if((v2 & 2) != 0) {
            f1 = 0.0f;
        }
        if((v2 & 16) != 0) {
            z = false;
        }
        return h.AnimationState(f, f1, ((v2 & 4) == 0 ? v : 0x8000000000000000L), ((v2 & 8) == 0 ? v1 : 0x8000000000000000L), z);
    }

    public static g AnimationState$default(F0 f00, Object object0, Object object1, long v, long v1, boolean z, int v2, Object object2) {
        long v3 = (v2 & 8) == 0 ? v : 0x8000000000000000L;
        long v4 = (v2 & 16) == 0 ? v1 : 0x8000000000000000L;
        return (v2 & 0x20) == 0 ? h.AnimationState(f00, object0, object1, v3, v4, z) : h.AnimationState(f00, object0, object1, v3, v4, false);
    }

    public static final g copy(g g0, float f, float f1, long v, long v1, boolean z) {
        return new g(g0.getTypeConverter(), f, n.AnimationVector(f1), v, v1, z);
    }

    public static final g copy(g g0, Object object0, m m0, long v, long v1, boolean z) {
        return new g(g0.getTypeConverter(), object0, m0, v, v1, z);
    }

    public static g copy$default(g g0, float f, float f1, long v, long v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            f = ((Number)g0.getValue()).floatValue();
        }
        if((v2 & 2) != 0) {
            f1 = ((i)g0.getVelocityVector()).getValue();
        }
        if((v2 & 4) != 0) {
            v = g0.getLastFrameTimeNanos();
        }
        if((v2 & 8) != 0) {
            v1 = g0.getFinishedTimeNanos();
        }
        if((v2 & 16) != 0) {
            z = g0.isRunning();
        }
        return h.copy(g0, f, f1, v, v1, z);
    }

    public static g copy$default(g g0, Object object0, m m0, long v, long v1, boolean z, int v2, Object object1) {
        if((v2 & 1) != 0) {
            object0 = g0.getValue();
        }
        if((v2 & 2) != 0) {
            m0 = n.copy(g0.getVelocityVector());
        }
        if((v2 & 4) != 0) {
            v = g0.getLastFrameTimeNanos();
        }
        if((v2 & 8) != 0) {
            v1 = g0.getFinishedTimeNanos();
        }
        if((v2 & 16) != 0) {
            z = g0.isRunning();
        }
        return h.copy(g0, object0, m0, v, v1, z);
    }

    public static final m createZeroVectorFrom(F0 f00, Object object0) {
        m m0 = (m)((G0)f00).getConvertToVector().invoke(object0);
        m0.reset$animation_core_release();
        return m0;
    }

    public static final boolean isFinished(g g0) {
        return g0.getFinishedTimeNanos() != 0x8000000000000000L;
    }
}

