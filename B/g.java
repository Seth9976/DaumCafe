package B;

import O.r;
import U7.q;
import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.L0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class g implements w1 {
    public static final int $stable;
    public final q a;

    public g(q q0) {
        super();
        this.a = q0;
    }

    @Override  // androidx.compose.ui.graphics.w1
    public O0 createOutline-Pq9zytI(long v, LayoutDirection layoutDirection0, e e0) {
        U0 u00 = B.Path();
        r r0 = r.box-impl(v);
        this.a.invoke(u00, r0, layoutDirection0);
        ((androidx.compose.ui.graphics.r)u00).close();
        return new L0(((androidx.compose.ui.graphics.r)u00));
    }

    @Override
    public boolean equals(Object object0) {
        q q0 = null;
        if(this == object0) {
            return true;
        }
        g g0 = object0 instanceof g ? ((g)object0) : null;
        if(g0 != null) {
            q0 = g0.a;
        }
        return q0 == this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }
}

