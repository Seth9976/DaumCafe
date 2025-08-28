package androidx.compose.ui.draw;

import W.a;
import androidx.collection.c0;
import androidx.collection.s0;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.u0;

public final class p implements u0 {
    public c0 a;
    public u0 b;

    public p() {
        super();
    }

    @Override  // androidx.compose.ui.graphics.u0
    public GraphicsLayer createGraphicsLayer() {
        u0 u00 = this.b;
        if(u00 == null) {
            a.throwIllegalStateException("GraphicsContext not provided");
        }
        GraphicsLayer graphicsLayer0 = u00.createGraphicsLayer();
        c0 c00 = this.a;
        if(c00 == null) {
            this.a = s0.mutableObjectListOf(graphicsLayer0);
            return graphicsLayer0;
        }
        c00.add(graphicsLayer0);
        return graphicsLayer0;
    }

    public final u0 getGraphicsContext() {
        return this.b;
    }

    @Override  // androidx.compose.ui.graphics.u0
    public void releaseGraphicsLayer(GraphicsLayer graphicsLayer0) {
        u0 u00 = this.b;
        if(u00 != null) {
            u00.releaseGraphicsLayer(graphicsLayer0);
        }
    }

    public final void releaseGraphicsLayers() {
        c0 c00 = this.a;
        if(c00 != null) {
            Object[] arr_object = c00.content;
            int v = c00._size;
            for(int v1 = 0; v1 < v; ++v1) {
                this.releaseGraphicsLayer(((GraphicsLayer)arr_object[v1]));
            }
            c00.clear();
        }
    }

    public final void setGraphicsContext(u0 u00) {
        this.releaseGraphicsLayers();
        this.b = u00;
    }
}

