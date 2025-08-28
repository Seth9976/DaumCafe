package androidx.compose.animation;

import O.l;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class c0 implements Q {
    @Override  // androidx.compose.animation.Q
    public U0 getClipPath(Y y0, l l0, LayoutDirection layoutDirection0, e e0) {
        Y y1 = y0.getParentSharedContentState();
        return y1 == null ? null : y1.getClipPathInOverlay();
    }
}

