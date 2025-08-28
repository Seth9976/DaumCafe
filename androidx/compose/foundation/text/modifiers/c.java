package androidx.compose.foundation.text.modifiers;

import Z7.B;
import androidx.compose.foundation.text.O;
import androidx.compose.ui.text.style.Q;

public abstract class c {
    public static final long finalConstraints-tfFHcEY(long v, boolean z, int v1, float f) {
        int v2 = c.finalMaxWidth-tfFHcEY(v, z, v1, f);
        return g0.c.Companion.fitPrioritizingWidth-Zbe2FdA(0, v2, 0, g0.c.getMaxHeight-impl(v));
    }

    // 去混淆评级： 低(20)
    public static final int finalMaxLines-xdlQI24(boolean z, int v, int v1) {
        return !z && Q.equals-impl0(v, Q.Companion.getEllipsis-gIe3tQ8()) ? 1 : B.coerceAtLeast(v1, 1);
    }

    public static final int finalMaxWidth-tfFHcEY(long v, boolean z, int v1, float f) {
        int v2 = !z && !Q.equals-impl0(v1, Q.Companion.getEllipsis-gIe3tQ8()) || !g0.c.getHasBoundedWidth-impl(v) ? 0x7FFFFFFF : g0.c.getMaxWidth-impl(v);
        return g0.c.getMinWidth-impl(v) == v2 ? v2 : B.coerceIn(O.ceilToIntPx(f), g0.c.getMinWidth-impl(v), v2);
    }
}

