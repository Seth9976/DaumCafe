package androidx.compose.ui.platform;

import android.view.RenderNode;

public final class l1 {
    public static final l1 INSTANCE;

    static {
        l1.INSTANCE = new l1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getAmbientShadowColor(RenderNode renderNode0) {
        return renderNode0.getAmbientShadowColor();
    }

    public final int getSpotShadowColor(RenderNode renderNode0) {
        return renderNode0.getSpotShadowColor();
    }

    public final void setAmbientShadowColor(RenderNode renderNode0, int v) {
        renderNode0.setAmbientShadowColor(v);
    }

    public final void setSpotShadowColor(RenderNode renderNode0, int v) {
        renderNode0.setSpotShadowColor(v);
    }
}

