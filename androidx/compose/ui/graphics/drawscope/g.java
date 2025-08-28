package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;

public interface g {
    default T getCanvas() {
        return new l();
    }

    default e getDensity() {
        return h.getDefaultDensity();
    }

    default GraphicsLayer getGraphicsLayer() {
        return null;
    }

    default LayoutDirection getLayoutDirection() {
        return LayoutDirection.Ltr;
    }

    long getSize-NH-jbRc();

    k getTransform();

    default void setCanvas(T t0) {
    }

    default void setDensity(e e0) {
    }

    default void setGraphicsLayer(GraphicsLayer graphicsLayer0) {
    }

    default void setLayoutDirection(LayoutDirection layoutDirection0) {
    }

    void setSize-uvyYCjk(long arg1);
}

