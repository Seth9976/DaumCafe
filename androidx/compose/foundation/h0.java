package androidx.compose.foundation;

import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;

public final class h0 implements V {
    public static final h0 INSTANCE;

    static {
        h0.INSTANCE = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.V
    public void drawIndication(f f0) {
        ((Y)f0).drawContent();
    }
}

