package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.ui.w;

public interface d extends AnimatedVisibilityScope {
    @Override  // androidx.compose.animation.AnimatedVisibilityScope
    default w animateEnterExit(w w0, x x0, A a0, String s) {
        return AnimatedVisibilityScope.super.animateEnterExit(w0, x0, a0, s);
    }

    @Override  // androidx.compose.animation.AnimatedVisibilityScope
    Transition getTransition();
}

