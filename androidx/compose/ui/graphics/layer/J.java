package androidx.compose.ui.graphics.layer;

import android.graphics.Paint;
import android.graphics.RenderNode;
import android.view.View;

public abstract class j {
    public static RenderNode b() {
        return new RenderNode("graphicsLayer");
    }

    public static void i(RenderNode renderNode0, Paint paint0) {
        renderNode0.setUseCompositingLayer(true, paint0);
    }

    public static void k(View view0) {
        view0.setForceDarkAllowed(false);
    }

    public static void n(RenderNode renderNode0) {
        renderNode0.setHasOverlappingRendering(true);
    }

    public static void q(RenderNode renderNode0, Paint paint0) {
        renderNode0.setUseCompositingLayer(false, paint0);
    }

    public static void t(RenderNode renderNode0) {
        renderNode0.setHasOverlappingRendering(false);
    }

    public static void x(RenderNode renderNode0) {
        renderNode0.setClipToBounds(false);
    }
}

