package androidx.compose.ui.graphics;

import androidx.compose.runtime.p1;
import androidx.compose.ui.graphics.layer.GraphicsLayer;

public final class v0 implements p1 {
    public final u0 b;
    public final GraphicsLayer c;

    public v0(u0 u00) {
        super();
        this.b = u00;
        this.c = u00.createGraphicsLayer();
    }

    public final GraphicsLayer getGraphicsLayer() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        this.b.releaseGraphicsLayer(this.c);
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        this.b.releaseGraphicsLayer(this.c);
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
    }
}

