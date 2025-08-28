package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.ui.w;

public final class e implements AnimatedVisibilityScope, d {
    public final AnimatedVisibilityScope a;

    public e(AnimatedVisibilityScope animatedVisibilityScope0) {
        super();
        this.a = animatedVisibilityScope0;
    }

    @Override  // androidx.compose.animation.d, androidx.compose.animation.AnimatedVisibilityScope
    public w animateEnterExit(w w0, x x0, A a0, String s) {
        return this.a.animateEnterExit(w0, x0, a0, s);
    }

    @Override  // androidx.compose.animation.d, androidx.compose.animation.AnimatedVisibilityScope
    public Transition getTransition() {
        return this.a.getTransition();
    }
}

