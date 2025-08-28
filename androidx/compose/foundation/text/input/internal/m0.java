package androidx.compose.foundation.text.input.internal;

import O.l;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.x1;
import g0.e;

public abstract class m0 {
    public static final float a;

    static {
        m0.a = 2.0f;
    }

    public static final l access$getCursorRectInScroller(e e0, l l0, boolean z, int v) {
        int v1 = e0.roundToPx-0680j_4(m0.a);
        float f = z ? ((float)v) - l0.getRight() : l0.getLeft();
        return z ? l.copy$default(l0, f, 0.0f, ((float)v) - l0.getRight() + ((float)v1), 0.0f, 10, null) : l.copy$default(l0, f, 0.0f, l0.getLeft() + ((float)v1), 0.0f, 10, null);
    }

    public static final boolean access$isSpecified(P p0) {
        return !(p0 instanceof x1) || ((x1)p0).getValue-0d7_KjU() != 16L;
    }

    public static final float access$roundToNext(float f) {
        if(!Float.isNaN(f) && !Float.isInfinite(f)) {
            return f > 0.0f ? ((float)Math.ceil(f)) : ((float)Math.floor(f));
        }
        return f;
    }
}

