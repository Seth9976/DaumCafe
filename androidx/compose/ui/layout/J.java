package androidx.compose.ui.layout;

import androidx.compose.ui.node.I0;

public final class j implements I0 {
    public final ApproachLayoutModifierNode a;

    public j(ApproachLayoutModifierNode approachLayoutModifierNode0) {
        super();
        this.a = approachLayoutModifierNode0;
    }

    @Override  // androidx.compose.ui.node.I0
    public final o0 measure-3p2s80s(l l0, m0 m00, long v) {
        return this.a.approachMeasure-3p2s80s(l0, m00, v);
    }
}

