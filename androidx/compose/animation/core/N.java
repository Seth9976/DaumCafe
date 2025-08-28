package androidx.compose.animation.core;

import kotlin.jvm.internal.A;

public abstract class n {
    public static final i AnimationVector(float f) {
        return new i(f);
    }

    public static final j AnimationVector(float f, float f1) {
        return new j(f, f1);
    }

    public static final k AnimationVector(float f, float f1, float f2) {
        return new k(f, f1, f2);
    }

    public static final l AnimationVector(float f, float f1, float f2, float f3) {
        return new l(f, f1, f2, f3);
    }

    public static final m copy(m m0) {
        m m1 = n.newInstance(m0);
        int v = m1.getSize$animation_core_release();
        for(int v1 = 0; v1 < v; ++v1) {
            m1.set$animation_core_release(v1, m0.get$animation_core_release(v1));
        }
        return m1;
    }

    public static final void copyFrom(m m0, m m1) {
        int v = m0.getSize$animation_core_release();
        for(int v1 = 0; v1 < v; ++v1) {
            m0.set$animation_core_release(v1, m1.get$animation_core_release(v1));
        }
    }

    public static final m newInstance(m m0) {
        m m1 = m0.newVector$animation_core_release();
        A.checkNotNull(m1, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return m1;
    }
}

