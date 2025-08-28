package androidx.lifecycle.compose;

import U7.l;
import androidx.lifecycle.F;
import androidx.lifecycle.y;

public final class n implements F {
    public static final int $stable = 8;
    public final y b;

    public n(y y0) {
        super();
        this.b = y0;
    }

    @Override  // androidx.lifecycle.F
    public y getLifecycle() {
        return this.b;
    }

    public final o onStopOrDispose(l l0) {
        return new m(l0, this);
    }
}

