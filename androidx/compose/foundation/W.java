package androidx.compose.foundation;

import O.l;
import O.r;
import androidx.compose.ui.graphics.M0;
import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class w implements w1 {
    @Override  // androidx.compose.ui.graphics.w1
    public O0 createOutline-Pq9zytI(long v, LayoutDirection layoutDirection0, e e0) {
        float f = (float)e0.roundToPx-0680j_4(y.getMaxSupportedElevation());
        return new M0(new l(0.0f, -f, r.getWidth-impl(v), r.getHeight-impl(v) + f));
    }
}

