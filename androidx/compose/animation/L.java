package androidx.compose.animation;

import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;

public abstract class l {
    public static final l0 a;

    static {
        l.a = f.spring$default(0.0f, 400.0f, a1.getVisibilityThreshold(O.l.Companion), 1, null);
    }

    public static final l0 access$getDefaultBoundsAnimation$p() {
        return l.a;
    }
}

