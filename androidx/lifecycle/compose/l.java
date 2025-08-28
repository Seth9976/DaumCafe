package androidx.lifecycle.compose;

import androidx.lifecycle.F;
import androidx.lifecycle.y;

public final class l implements F {
    public static final int $stable = 8;
    public final y b;

    public l(y y0) {
        super();
        this.b = y0;
    }

    @Override  // androidx.lifecycle.F
    public y getLifecycle() {
        return this.b;
    }

    public final j onPauseOrDispose(U7.l l0) {
        return new k(l0, this);
    }
}

