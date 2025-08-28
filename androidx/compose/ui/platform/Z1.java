package androidx.compose.ui.platform;

import M0.b;

public final class z1 implements b {
    public final a a;

    public z1(a a0) {
        super();
        this.a = a0;
    }

    @Override  // M0.b
    public final void onRelease() {
        this.a.disposeComposition();
    }
}

