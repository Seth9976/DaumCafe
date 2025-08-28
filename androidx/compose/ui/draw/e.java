package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;

public interface e extends r {
    @Override  // androidx.compose.ui.node.r
    void draw(f arg1);

    @Override  // androidx.compose.ui.node.r
    v getNode();

    void invalidateDrawCache();

    @Override  // androidx.compose.ui.node.r
    default void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }
}

