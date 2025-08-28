package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public interface s {
    static float access$getSpacing-D9Ej5fM$jd(s s0) {
        return s0.super.getSpacing-D9Ej5fM();
    }

    void arrange(e arg1, int arg2, int[] arg3, LayoutDirection arg4, int[] arg5);

    default float getSpacing-D9Ej5fM() {
        return 0.0f;
    }
}

