package androidx.compose.ui.node;

import androidx.compose.ui.semantics.w;
import androidx.compose.ui.v;

public interface f1 extends j {
    void applySemantics(w arg1);

    @Override  // androidx.compose.ui.node.j
    v getNode();

    default boolean getShouldClearDescendantSemantics() {
        return false;
    }

    default boolean getShouldMergeDescendantSemantics() {
        return false;
    }
}

