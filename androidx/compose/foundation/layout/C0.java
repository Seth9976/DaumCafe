package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.s;

public abstract class c0 {
    public static final int $stable;
    public static final X Companion;
    public static final W a;
    public static final a0 b;
    public static final Y c;

    static {
        c0.Companion = new X(null);
        c0.a = W.INSTANCE;
        c0.b = a0.INSTANCE;
        c0.c = Y.INSTANCE;
    }

    public c0(s s0) {
        super();
    }

    public abstract int align$foundation_layout_release(int arg1, LayoutDirection arg2, N0 arg3, int arg4);

    public Integer calculateAlignmentLinePosition$foundation_layout_release(N0 n00) {
        return null;
    }

    public boolean isRelative$foundation_layout_release() {
        return false;
    }
}

