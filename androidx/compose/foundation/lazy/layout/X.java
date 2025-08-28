package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import g0.u;

public abstract class x {
    public static final l0 a;

    static {
        x.a = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
    }

    public static final l0 access$getInterruptionSpec$p() {
        return x.a;
    }
}

