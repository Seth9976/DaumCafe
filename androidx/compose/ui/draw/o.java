package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.w;

public abstract class o {
    public static final w scale(w w0, float f) {
        return o.scale(w0, f, f);
    }

    public static final w scale(w w0, float f, float f1) {
        return f != 1.0f || f1 != 1.0f ? w0.graphicsLayer-Ap8cVGQ$default(w0, f, f1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFC, null) : w0;
    }
}

