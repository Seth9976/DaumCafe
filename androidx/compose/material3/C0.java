package androidx.compose.material3;

import androidx.compose.foundation.gestures.snapping.m;

public final class c0 implements m {
    public final m a;

    public c0(m m0) {
        super();
        this.a = m0;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateApproachOffset(float f, float f1) {
        return 0.0f;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateSnapOffset(float f) {
        return this.a.calculateSnapOffset(f);
    }
}

