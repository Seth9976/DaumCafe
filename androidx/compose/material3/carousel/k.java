package androidx.compose.material3.carousel;

import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class k implements w1 {
    public final i a;

    public k(i i0) {
        super();
        this.a = i0;
    }

    @Override  // androidx.compose.ui.graphics.w1
    public O0 createOutline-Pq9zytI(long v, LayoutDirection layoutDirection0, e e0) {
        return new M0(this.a.getMaskRect());
    }
}

