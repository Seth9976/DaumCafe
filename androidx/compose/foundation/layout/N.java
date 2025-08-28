package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class n implements s {
    @Override  // androidx.compose.foundation.layout.s
    public void arrange(e e0, int v, int[] arr_v, LayoutDirection layoutDirection0, int[] arr_v1) {
        Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(v, arr_v, arr_v1, false);
    }

    @Override  // androidx.compose.foundation.layout.s
    public float getSpacing-D9Ej5fM() {
        return s.super.getSpacing-D9Ej5fM();
    }

    @Override
    public String toString() {
        return "AbsoluteArrangement#SpaceBetween";
    }
}

