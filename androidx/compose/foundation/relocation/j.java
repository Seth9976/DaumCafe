package androidx.compose.foundation.relocation;

import O.l;
import android.graphics.Rect;

public abstract class j {
    public static final Rect access$toRect(l l0) {
        return new Rect(((int)l0.getLeft()), ((int)l0.getTop()), ((int)l0.getRight()), ((int)l0.getBottom()));
    }

    public static final a defaultBringIntoViewParent(androidx.compose.ui.node.j j0) {
        return new i(j0);
    }
}

