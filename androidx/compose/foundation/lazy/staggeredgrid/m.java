package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.P;
import java.util.List;

public final class m extends q {
    public final n e;

    public m(n n0, boolean z, g g0, P p0, y y0) {
        this.e = n0;
        super(z, g0, p0, y0);
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.q
    public t createItem-pitSLOA(int v, int v1, int v2, Object object0, Object object1, List list0, long v3) {
        return new t(v, object0, list0, this.e.isVertical(), this.e.getMainAxisSpacing(), v1, v2, this.e.getBeforeContentPadding(), this.e.getAfterContentPadding(), object1, this.e.getState().getItemAnimator$foundation_release(), v3, null);
    }
}

