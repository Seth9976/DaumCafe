package androidx.compose.animation.core;

import androidx.compose.runtime.Y;

public final class y0 implements Y {
    public final Transition a;
    public final Transition b;

    public y0(Transition transition0, Transition transition1) {
        this.a = transition0;
        this.b = transition1;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.removeTransition$animation_core_release(this.b);
    }
}

