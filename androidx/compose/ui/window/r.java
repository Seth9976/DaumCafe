package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import kotlin.collections.h0;

public final class r extends s {
    public r() {
        super();
    }

    @Override  // androidx.compose.ui.window.s
    public void setGestureExclusionRects(View view0, int v, int v1) {
        view0.setSystemGestureExclusionRects(h0.mutableListOf(new Rect[]{new Rect(0, 0, v, v1)}));
    }
}

