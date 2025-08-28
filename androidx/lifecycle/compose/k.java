package androidx.lifecycle.compose;

import U7.l;

public final class k implements j {
    public final l a;
    public final androidx.lifecycle.compose.l b;

    public k(l l0, androidx.lifecycle.compose.l l1) {
        this.a = l0;
        this.b = l1;
        super();
    }

    @Override  // androidx.lifecycle.compose.j
    public void runPauseOrOnDisposeEffect() {
        this.a.invoke(this.b);
    }
}

