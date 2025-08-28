package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.i;
import kotlin.jvm.internal.s;

public final class e0 {
    public e0(s s0) {
        super();
    }

    public final i getZeroVector() {
        return UpdatableAnimationState.g;
    }

    public final boolean isZeroish(float f) {
        return Math.abs(f) < 0.01f;
    }
}

