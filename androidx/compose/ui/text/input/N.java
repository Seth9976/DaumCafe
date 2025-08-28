package androidx.compose.ui.text.input;

import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;

public abstract class n {
    public static final long updateRangeAfterDelete-pWDy79M(long v, long v1) {
        int v2 = h0.getMin-impl(v);
        int v3 = h0.getMax-impl(v);
        if(h0.intersects-5zc-tL8(v1, v)) {
            if(h0.contains-5zc-tL8(v1, v)) {
                v2 = h0.getMin-impl(v1);
                return i0.TextRange(v2, v2);
            }
            if(h0.contains-5zc-tL8(v, v1)) {
                return i0.TextRange(v2, v3 - h0.getLength-impl(v1));
            }
            return h0.contains-impl(v1, v2) ? i0.TextRange(h0.getMin-impl(v1), v3 - h0.getLength-impl(v1)) : i0.TextRange(v2, h0.getMin-impl(v1));
        }
        return v3 <= h0.getMin-impl(v1) ? i0.TextRange(v2, v3) : i0.TextRange(v2 - h0.getLength-impl(v1), v3 - h0.getLength-impl(v1));
    }
}

