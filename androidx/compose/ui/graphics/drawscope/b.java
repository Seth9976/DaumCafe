package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.LayoutDirection;

public final class b implements g {
    public final k a;
    public GraphicsLayer b;
    public final c c;

    public b(c c0) {
        super();
        this.c = c0;
        this.a = e.access$asDrawTransform(this);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public T getCanvas() {
        return this.c.getDrawParams().getCanvas();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public g0.e getDensity() {
        return this.c.getDrawParams().getDensity();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public GraphicsLayer getGraphicsLayer() {
        return this.b;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public LayoutDirection getLayoutDirection() {
        return this.c.getDrawParams().getLayoutDirection();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public long getSize-NH-jbRc() {
        return this.c.getDrawParams().getSize-NH-jbRc();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public k getTransform() {
        return this.a;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public void setCanvas(T t0) {
        this.c.getDrawParams().setCanvas(t0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public void setDensity(g0.e e0) {
        this.c.getDrawParams().setDensity(e0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public void setGraphicsLayer(GraphicsLayer graphicsLayer0) {
        this.b = graphicsLayer0;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public void setLayoutDirection(LayoutDirection layoutDirection0) {
        this.c.getDrawParams().setLayoutDirection(layoutDirection0);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.g
    public void setSize-uvyYCjk(long v) {
        this.c.getDrawParams().setSize-uvyYCjk(v);
    }
}

