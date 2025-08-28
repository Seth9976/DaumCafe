package androidx.compose.ui.node;

import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.v;

public interface r extends j {
    void draw(f arg1);

    @Override  // androidx.compose.ui.node.j
    v getNode();

    default void onMeasureResultChanged() {
    }
}

