package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.e;

public interface g {
    public static final f Companion;

    static {
        g.Companion = f.a;
    }

    default float calculateScrollDistance(float f, float f1, float f2) {
        return g.Companion.defaultCalculateScrollDistance$foundation_release(f, f1, f2);
    }

    default e getScrollAnimationSpec() {
        return g.Companion.getDefaultScrollAnimationSpec();
    }
}

