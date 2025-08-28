package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.w;
import g0.A;

public final class j implements AnimatedVisibilityScope {
    public static final int $stable = 8;
    public Transition a;
    public final D0 b;

    public j(Transition transition0) {
        super();
        this.a = transition0;
        this.b = S1.mutableStateOf$default(A.box-impl(A.Companion.getZero-YbymL2g()), null, 2, null);
    }

    @Override  // androidx.compose.animation.AnimatedVisibilityScope
    public w animateEnterExit(w w0, x x0, androidx.compose.animation.A a0, String s) {
        return AnimatedVisibilityScope.super.animateEnterExit(w0, x0, a0, s);
    }

    public final D0 getTargetSize$animation_release() {
        return this.b;
    }

    @Override  // androidx.compose.animation.AnimatedVisibilityScope
    public Transition getTransition() {
        return this.a;
    }

    public void setTransition(Transition transition0) {
        this.a = transition0;
    }
}

