package androidx.compose.animation.core;

import androidx.compose.runtime.Y;

public final class z0 implements Y {
    public final Transition a;
    public final t0 b;

    public z0(Transition transition0, t0 t00) {
        this.a = transition0;
        this.b = t00;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.removeAnimation$animation_core_release(this.b);
    }
}

