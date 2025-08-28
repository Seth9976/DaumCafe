package androidx.compose.ui;

import androidx.compose.runtime.F;
import androidx.compose.ui.node.k;

public final class o extends v {
    public static final int $stable = 8;
    public F o;

    public o(F f0) {
        super();
        this.o = f0;
    }

    public final F getMap() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        k.requireLayoutNode(this).setCompositionLocalMap(this.o);
    }

    public final void setMap(F f0) {
        this.o = f0;
        k.requireLayoutNode(this).setCompositionLocalMap(f0);
    }
}

