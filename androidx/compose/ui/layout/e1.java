package androidx.compose.ui.layout;

import O.i;
import O.j;
import g0.A;

public final class e1 extends R0 {
    public static final int $stable;

    public e1() {
        super(null);
    }

    @Override  // androidx.compose.ui.layout.R0
    public float calculateCoordinate$ui_release(float f, N n0, N n1) {
        return i.getX-impl(n1.localPositionOf-R5De75A(n0, j.Offset(f, ((float)A.getHeight-impl(n0.getSize-YbymL2g())) / 2.0f)));
    }
}

