package androidx.compose.ui.node;

import androidx.compose.ui.layout.N;
import androidx.compose.ui.v;

public abstract class d1 {
    public static final N getLayoutCoordinates(c1 c10) {
        return k.requireCoordinator-64DMado(c10, 16);
    }

    public static final boolean isAttached(c1 c10) {
        return ((v)c10).getNode().isAttached();
    }
}

