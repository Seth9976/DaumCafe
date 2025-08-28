package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.t;
import g0.A;
import g0.u;
import g0.v;
import g0.x;
import kotlin.jvm.internal.s;

public final class c implements t {
    public static final int $stable;
    public final long a;

    public c(long v, s s0) {
        super();
        this.a = v;
    }

    @Override  // androidx.compose.ui.window.t
    public long calculatePosition-llwVHH4(x x0, long v, LayoutDirection layoutDirection0, long v1) {
        int v2 = x0.getLeft();
        int v3 = u.getX-impl(this.a);
        int v4 = A.getWidth-impl(v1);
        int v5 = A.getWidth-impl(v);
        return layoutDirection0 == LayoutDirection.Ltr ? v.IntOffset(d.alignPopupAxis(v3 + v2, v4, v5, true), d.alignPopupAxis$default(u.getY-impl(this.a) + x0.getTop(), A.getHeight-impl(v1), A.getHeight-impl(v), false, 8, null)) : v.IntOffset(d.alignPopupAxis(v3 + v2, v4, v5, false), d.alignPopupAxis$default(u.getY-impl(this.a) + x0.getTop(), A.getHeight-impl(v1), A.getHeight-impl(v), false, 8, null));
    }
}

