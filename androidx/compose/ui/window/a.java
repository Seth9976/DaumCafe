package androidx.compose.ui.window;

import androidx.compose.ui.g;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.u;
import g0.v;
import g0.x;
import kotlin.jvm.internal.s;

public final class a implements t {
    public static final int $stable;
    public final g a;
    public final long b;

    public a(g g0, long v, s s0) {
        super();
        this.a = g0;
        this.b = v;
    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        long v2 = A.Companion.getZero-YbymL2g();
        long v3 = x0.getSize-YbymL2g();
        long v4 = this.a.align-KFBX0sM(v2, v3, layoutDirection0);
        long v5 = A.Companion.getZero-YbymL2g();
        long v6 = u.unaryMinus-nOcc-ac(this.a.align-KFBX0sM(v5, v1, layoutDirection0));
        int v7 = u.getX-impl(this.b);
        return layoutDirection0 == LayoutDirection.Ltr ? u.plus-qkQi6aY(u.plus-qkQi6aY(u.plus-qkQi6aY(x0.getTopLeft-nOcc-ac(), v4), v6), v.IntOffset(v7, u.getY-impl(this.b))) : u.plus-qkQi6aY(u.plus-qkQi6aY(u.plus-qkQi6aY(x0.getTopLeft-nOcc-ac(), v4), v6), v.IntOffset(-v7, u.getY-impl(this.b)));
    }

    public final g getAlignment() {
        return this.a;
    }

    public final long getOffset-nOcc-ac() {
        return this.b;
    }
}

