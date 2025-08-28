package androidx.compose.ui.draganddrop;

import U7.l;
import androidx.compose.ui.node.j;
import androidx.compose.ui.v;

public interface d extends g, j {
    boolean acceptDragAndDropTransfer(b arg1);

    void drag-12SF9DM(h arg1, long arg2, l arg3);

    @Override  // androidx.compose.ui.node.j
    v getNode();

    @Override  // androidx.compose.ui.draganddrop.g
    default void onChanged(b b0) {
        g.super.onChanged(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    boolean onDrop(b arg1);

    @Override  // androidx.compose.ui.draganddrop.g
    default void onEnded(b b0) {
        g.super.onEnded(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    default void onEntered(b b0) {
        g.super.onEntered(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    default void onExited(b b0) {
        g.super.onExited(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    default void onMoved(b b0) {
        g.super.onMoved(b0);
    }

    @Override  // androidx.compose.ui.draganddrop.g
    default void onStarted(b b0) {
        g.super.onStarted(b0);
    }
}

