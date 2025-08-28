package androidx.compose.ui.node;

import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.v;

public interface c1 extends j {
    @Override  // androidx.compose.ui.node.j
    v getNode();

    default boolean interceptOutOfBoundsChildEvents() {
        return false;
    }

    void onCancelPointerInput();

    default void onDensityChange() {
        this.onCancelPointerInput();
    }

    void onPointerEvent-H0pRuoY(m arg1, PointerEventPass arg2, long arg3);

    default void onViewConfigurationChange() {
        this.onCancelPointerInput();
    }

    default boolean sharePointerInputWithSiblings() {
        return false;
    }
}

