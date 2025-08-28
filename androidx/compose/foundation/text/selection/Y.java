package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.style.ResolvedTextDirection;

public abstract class y {
    public static final float a;
    public static final float b;
    public static final SemanticsPropertyKey c;

    static {
        y.a = 25.0f;
        y.b = 25.0f;
        y.c = new SemanticsPropertyKey("SelectionHandleInfo", null, 2, null);
    }

    public static final long getAdjustedCoordinates-k-4lQ0M(long v) {
        return j.Offset(i.getX-impl(v), i.getY-impl(v) - 1.0f);
    }

    public static final float getHandleHeight() {
        return y.b;
    }

    public static final float getHandleWidth() {
        return y.a;
    }

    public static final SemanticsPropertyKey getSelectionHandleInfoKey() {
        return y.c;
    }

    // 去混淆评级： 低(30)
    public static final boolean isHandleLtrDirection(ResolvedTextDirection resolvedTextDirection0, boolean z) {
        return resolvedTextDirection0 == ResolvedTextDirection.Ltr && !z || resolvedTextDirection0 == ResolvedTextDirection.Rtl && z;
    }

    // 去混淆评级： 低(30)
    public static final boolean isLeftSelectionHandle(boolean z, ResolvedTextDirection resolvedTextDirection0, boolean z1) {
        return z ? y.isHandleLtrDirection(resolvedTextDirection0, z1) : !y.isHandleLtrDirection(resolvedTextDirection0, z1);
    }
}

