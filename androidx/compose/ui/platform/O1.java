package androidx.compose.ui.platform;

import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;

public final class o1 {
    public static final int $stable = 8;
    public final SemanticsNode a;
    public final Rect b;

    public o1(SemanticsNode semanticsNode0, Rect rect0) {
        super();
        this.a = semanticsNode0;
        this.b = rect0;
    }

    public final Rect getAdjustedBounds() {
        return this.b;
    }

    public final SemanticsNode getSemanticsNode() {
        return this.a;
    }
}

