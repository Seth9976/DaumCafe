package androidx.compose.ui.node;

import androidx.compose.ui.v;

public abstract class s {
    public static final void invalidateDraw(r r0) {
        if(((v)r0).getNode().isAttached()) {
            k.requireCoordinator-64DMado(r0, 1).invalidateLayer();
        }
    }
}

