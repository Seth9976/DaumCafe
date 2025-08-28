package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class y implements s {
    @Override  // androidx.compose.foundation.layout.s
    public void arrange(e e0, int v, int[] arr_v, LayoutDirection layoutDirection0, int[] arr_v1) {
        if(layoutDirection0 == LayoutDirection.Ltr) {
            Arrangement.INSTANCE.placeLeftOrTop$foundation_layout_release(arr_v, arr_v1, false);
            return;
        }
        Arrangement.INSTANCE.placeRightOrBottom$foundation_layout_release(v, arr_v, arr_v1, true);
    }

    @Override  // androidx.compose.foundation.layout.s
    public float getSpacing-D9Ej5fM() {
        return s.super.getSpacing-D9Ej5fM();
    }

    @Override
    public String toString() {
        return "Arrangement#Start";
    }
}

