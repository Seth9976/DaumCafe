package androidx.compose.ui.graphics.layer;

import android.view.View;

public final class y {
    public static final y INSTANCE;

    static {
        y.INSTANCE = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean rebuildOutline(View view0) {
        view0.invalidateOutline();
        return true;
    }
}

