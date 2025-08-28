package androidx.compose.material3.carousel;

import W7.d;
import androidx.compose.foundation.gestures.snapping.p;

public abstract class x {
    public static final p KeylineSnapPosition(m m0) {
        return new w(m0);
    }

    public static final int getSnapPositionOffset(A a0, int v, int v1) {
        if(!a0.isValid()) {
            return 0;
        }
        int v2 = a0.getDefaultKeylines().getLastFocalIndex() - a0.getDefaultKeylines().getFirstFocalIndex();
        int v3 = a0.getStartKeylineSteps().size() + v2;
        int v4 = a0.getEndKeylineSteps().size() + v2;
        int v5 = d.roundToInt(a0.getDefaultKeylines().getFirstFocal().getUnadjustedOffset() - a0.getItemMainAxisSize() / 2.0f);
        if(v < v3) {
            v5 = d.roundToInt(((r)a0.getStartKeylineSteps().get(Math.min(a0.getStartKeylineSteps().size() - 1, Math.max(0, v3 - 1 - v)))).getFirstFocal().getUnadjustedOffset() - a0.getItemMainAxisSize() / 2.0f);
        }
        return v1 <= v2 + 1 || v < v1 - v4 ? v5 : d.roundToInt(((r)a0.getEndKeylineSteps().get(Math.min(a0.getEndKeylineSteps().size() - 1, Math.max(0, v - v1 + v4)))).getFirstFocal().getUnadjustedOffset() - a0.getItemMainAxisSize() / 2.0f);
    }
}

