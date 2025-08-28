package androidx.compose.ui.platform;

import android.view.RenderNode;

public final class k1 {
    public static final k1 INSTANCE;

    static {
        k1.INSTANCE = new k1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void discardDisplayList(RenderNode renderNode0) {
        renderNode0.discardDisplayList();
    }
}

