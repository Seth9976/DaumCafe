package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public interface t extends A, s {
    static float access$getSpacing-D9Ej5fM$jd(t t0) {
        return t0.super.getSpacing-D9Ej5fM();
    }

    @Override  // androidx.compose.foundation.layout.s
    void arrange(e arg1, int arg2, int[] arg3, LayoutDirection arg4, int[] arg5);

    @Override  // androidx.compose.foundation.layout.A
    void arrange(e arg1, int arg2, int[] arg3, int[] arg4);

    @Override  // androidx.compose.foundation.layout.s, androidx.compose.foundation.layout.A
    default float getSpacing-D9Ej5fM() {
        return 0.0f;
    }
}

