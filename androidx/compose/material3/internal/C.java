package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;

public abstract class c {
    public static final float a;
    public static final w b;

    static {
        c.a = 10.0f;
        c.b = PaddingKt.padding-VpY3zN4$default(q.semantics(W.layout(w.Companion, AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.1.INSTANCE), true, AccessibilityUtilKt.IncreaseHorizontalSemanticsBounds.2.INSTANCE), 10.0f, 0.0f, 2, null);
    }

    public static final float getHorizontalSemanticsBoundsPadding() {
        return c.a;
    }

    public static void getHorizontalSemanticsBoundsPadding$annotations() {
    }

    public static final w getIncreaseHorizontalSemanticsBounds() {
        return c.b;
    }
}

