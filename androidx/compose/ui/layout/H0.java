package androidx.compose.ui.layout;

import androidx.compose.ui.node.j0;
import androidx.compose.ui.unit.LayoutDirection;

public final class h0 extends M0 {
    public final j0 b;

    public h0(j0 j00) {
        super();
        this.b = j00;
    }

    @Override  // androidx.compose.ui.layout.M0
    public final LayoutDirection a() {
        return this.b.getLayoutDirection();
    }

    @Override  // androidx.compose.ui.layout.M0
    public final int b() {
        return this.b.getMeasuredWidth();
    }

    @Override  // androidx.compose.ui.layout.M0
    public float current(R0 r00, float f) {
        return this.b.findRulerValue(r00, f);
    }

    @Override  // androidx.compose.ui.layout.M0
    public N getCoordinates() {
        j0 j00 = this.b;
        N n0 = j00.isPlacingForAlignment$ui_release() ? null : j00.getCoordinates();
        if(n0 == null) {
            j00.getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
        }
        return n0;
    }
}

