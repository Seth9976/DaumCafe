package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import androidx.compose.ui.g;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.t;
import g0.A;
import g0.u;
import g0.v;
import g0.x;

public final class f implements t {
    public static final int $stable;
    public final g a;
    public final k b;
    public long c;

    public f(g g0, k k0) {
        super();
        this.a = g0;
        this.b = k0;
        this.c = i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        long v2 = this.b.provide-F1C5BW0();
        if(!j.isSpecified-k-4lQ0M(v2)) {
            v2 = this.c;
        }
        this.c = v2;
        long v3 = A.Companion.getZero-YbymL2g();
        return u.plus-qkQi6aY(u.plus-qkQi6aY(x0.getTopLeft-nOcc-ac(), v.round-k-4lQ0M(v2)), this.a.align-KFBX0sM(v1, v3, layoutDirection0));
    }
}

