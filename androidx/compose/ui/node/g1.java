package androidx.compose.ui.node;

import O.l;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.v;

public abstract class g1 {
    public static final boolean getUseMinimumTouchTarget(o o0) {
        return SemanticsConfigurationKt.getOrNull(o0, n.INSTANCE.getOnClick()) != null;
    }

    public static final void invalidateSemantics(f1 f10) {
        k.requireLayoutNode(f10).invalidateSemantics$ui_release();
    }

    public static final l touchBoundsInRoot(v v0, boolean z) {
        if(!v0.getNode().isAttached()) {
            return l.Companion.getZero();
        }
        return z ? k.requireCoordinator-64DMado(v0, 8).touchBoundsInRoot() : O.boundsInRoot(k.requireCoordinator-64DMado(v0, 8));
    }
}

