package androidx.lifecycle.compose;

import U7.l;

public final class m implements o {
    public final l a;
    public final n b;

    public m(l l0, n n0) {
        this.a = l0;
        this.b = n0;
        super();
    }

    @Override  // androidx.lifecycle.compose.o
    public void runStopOrDisposeEffect() {
        this.a.invoke(this.b);
    }
}

