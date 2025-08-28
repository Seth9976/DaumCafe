package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public final class v implements t {
    public final float a;

    public v() {
        super();
        this.a = 0.0f;
    }

    @Override  // androidx.compose.foundation.layout.t
    public void arrange(e e0, int v, int[] arr_v, LayoutDirection layoutDirection0, int[] arr_v1) {
        if(layoutDirection0 == LayoutDirection.Ltr) {
            Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(v, arr_v, arr_v1, false);
            return;
        }
        Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(v, arr_v, arr_v1, true);
    }

    @Override  // androidx.compose.foundation.layout.t
    public void arrange(e e0, int v, int[] arr_v, int[] arr_v1) {
        Arrangement.INSTANCE.placeSpaceBetween$foundation_layout_release(v, arr_v, arr_v1, false);
    }

    @Override  // androidx.compose.foundation.layout.t
    public float getSpacing-D9Ej5fM() {
        return this.a;
    }

    @Override
    public String toString() {
        return "Arrangement#SpaceBetween";
    }
}

