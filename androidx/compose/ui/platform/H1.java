package androidx.compose.ui.platform;

import T1.a;
import android.graphics.RenderNode;
import androidx.compose.ui.graphics.n1;

public final class h1 {
    public static final h1 INSTANCE;

    static {
        h1.INSTANCE = new h1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setRenderEffect(RenderNode renderNode0, n1 n10) {
        a.v(renderNode0, (n10 == null ? null : n10.asAndroidRenderEffect()));
    }
}

