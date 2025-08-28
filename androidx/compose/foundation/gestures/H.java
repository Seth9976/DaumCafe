package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.x;

public final class h implements g {
    public final E0 a;

    public h() {
        super();
        this.a = f.tween$default(0x7D, 0, new x(0.25f, 0.1f, 0.25f, 1.0f), 2, null);
    }

    @Override  // androidx.compose.foundation.gestures.g
    public float calculateScrollDistance(float f, float f1, float f2) {
        float f3 = Math.abs(f1 + f - f);
        return f - (f3 > f2 || f2 - (0.3f * f2 - 0.0f * f3) >= f3 ? 0.3f * f2 - 0.0f * f3 : f2 - f3);
    }

    public final float getChildFraction() {
        return 0.0f;
    }

    public final float getParentFraction() {
        return 0.3f;
    }

    @Override  // androidx.compose.foundation.gestures.g
    public e getScrollAnimationSpec() {
        return this.a;
    }
}

